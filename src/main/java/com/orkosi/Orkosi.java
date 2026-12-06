package com.orkosi;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.TextNode;
import java.io.IOException;
import java.lang.reflect.Array;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The client of the Orkosi API.
 *
 * <pre>{@code
 * Orkosi orkosi = new Orkosi(); // reads ORKOSI_API_KEY
 * JsonNode me = orkosi.account().me().get("data");
 * JsonNode products = orkosi.products().listProducts(Map.of("limit", 10)).get("data");
 * }</pre>
 *
 * <p>One accessor per area of the API ({@code account()}, {@code products()}, {@code tasks()} and more), one method
 * per route. A method takes the values of the route in order, then the JSON body when the route takes one, then the
 * query parameters when it has any, and returns the parsed JSON answer as the API sent it. A failed call throws an
 * {@link OrkosiException}. A client is immutable and safe to share between threads.
 */
public final class Orkosi extends OrkosiApi {
    private static final String DEFAULT_ORIGIN = "https://orkosi.com";
    private static final String API_PREFIX = "/api/v1/public";
    private static final long MAX_RETRY_WAIT_MS = 30_000;
    private static final Pattern PLACEHOLDER = Pattern.compile("\\{[^}]+}");
    /** Text after the JSON value is an error, so a gateway's "404 page not found" is read as text, not as 404. */
    private static final ObjectMapper JSON =
            new ObjectMapper().enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);

    private final String apiKey;
    private final String baseUrl;
    private final Duration timeout;
    private final int maxRetries;
    private final Transport transport;
    private final Sleeper sleeper;

    /** Creates a client with the API key of the environment variable {@code ORKOSI_API_KEY}. */
    public Orkosi() {
        this(builder());
    }

    /**
     * Creates a client with an API key.
     *
     * @param apiKey the key, which looks like {@code ak_...}; null or empty reads {@code ORKOSI_API_KEY}
     */
    public Orkosi(String apiKey) {
        this(builder().apiKey(apiKey));
    }

    private Orkosi(Builder options) {
        this.apiKey = firstSet(options.apiKey, options.env.apply("ORKOSI_API_KEY"));
        this.baseUrl = apiBase(firstSet(options.baseUrl, options.env.apply("ORKOSI_API_URL"), DEFAULT_ORIGIN));
        this.timeout = options.timeout;
        this.maxRetries = options.maxRetries;
        this.transport = options.transport != null ? options.transport : new HttpTransport(options.timeout);
        this.sleeper = options.sleeper != null ? options.sleeper : Thread::sleep;
    }

    /**
     * Starts a client with options: the key, the server, the timeout, the retries, the transport.
     *
     * @return a builder holding the defaults
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * The address every call starts with.
     *
     * @return the server address followed by {@code /api/v1/public}
     */
    public String getBaseUrl() {
        return baseUrl;
    }

    /**
     * The time one attempt may take.
     *
     * @return the timeout, 60 seconds unless set
     */
    public Duration getTimeout() {
        return timeout;
    }

    /**
     * How many times a call is repeated after a rate limit or an unreachable gateway.
     *
     * @return the number of retries, 2 unless set
     */
    public int getMaxRetries() {
        return maxRetries;
    }

    /**
     * One call to the API, sent with the API key. The generated methods use it; it is also the way to reach a route
     * this version of the library does not name yet.
     *
     * @param method GET, POST, PATCH, PUT or DELETE
     * @param path the route under /api/v1/public, for example {@code /products}; see {@link #path(String, Object...)}
     * @param query the query parameters, or null for none
     * @param body the JSON to send (a Map, a JsonNode or any object Jackson can write), or null to send none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws OrkosiException when the API answers outside 2xx, or does not answer
     */
    @Override
    public JsonNode request(String method, String path, Map<String, Object> query, Object body) {
        return request(method, path, query, body, true);
    }

    /**
     * One call to the API, with or without the API key.
     *
     * @param method GET, POST, PATCH, PUT or DELETE
     * @param path the route under /api/v1/public, for example {@code /products}
     * @param query the query parameters, or null for none
     * @param body the JSON to send (a Map, a JsonNode or any object Jackson can write), or null to send none
     * @param auth false for the routes that need no key (signup, health, the API document)
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws OrkosiException when the API answers outside 2xx, or does not answer
     */
    @Override
    public JsonNode request(String method, String path, Map<String, Object> query, Object body, boolean auth) {
        String verb = Objects.requireNonNull(method, "method").toUpperCase(Locale.ROOT);
        String route = Objects.requireNonNull(path, "path").startsWith("/") ? path : "/" + path;
        if (auth && apiKey == null) {
            throw new OrkosiException(
                    "No API key: pass one to new Orkosi(apiKey) or set ORKOSI_API_KEY."
                            + " See https://orkosi.com/docs/ai-agents for how to get one.",
                    0,
                    "NO_API_KEY",
                    null,
                    null);
        }
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("Accept", "application/json");
        headers.put("User-Agent", "orkosi-java/" + Version.VERSION);
        if (auth) {
            headers.put("Authorization", "Bearer " + apiKey);
        }
        if (body != null) {
            headers.put("Content-Type", "application/json");
        }
        Transport.Request request = new Transport.Request(
                verb, baseUrl + route + queryString(query), headers, body == null ? null : writeJson(body), timeout);

        boolean read = "GET".equals(verb);
        for (int attempt = 0; ; attempt++) {
            boolean last = attempt >= maxRetries;
            Transport.Response response;
            try {
                response = Objects.requireNonNull(transport.send(request), "the transport returned no answer");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new OrkosiConnectionException(verb + " " + route + ": interrupted", e);
            } catch (IOException | RuntimeException e) {
                // A request that never got an answer is repeated only when repeating it cannot act twice.
                if (read && !last) {
                    pause(retryWait(null, attempt), verb, route);
                    continue;
                }
                String why = e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
                throw new OrkosiConnectionException(verb + " " + route + ": " + why, e);
            }
            // Answers that mean "not processed, try again": the rate limit for any call, and for a read a gateway
            // that did not reach the API.
            int status = response.getStatus();
            boolean retryable = status == 429 || (read && (status == 502 || status == 503 || status == 504));
            if (retryable && !last) {
                pause(retryWait(response, attempt), verb, route);
                continue;
            }
            return readAnswer(response, verb, route);
        }
    }

    /**
     * Fills the values of a route, percent-encoded, for {@link #request(String, String, Map, Object)}:
     * {@code Orkosi.path("/products/{id}/status", 42)} is {@code /products/42/status}.
     *
     * @param template the route with one <code>{name}</code> per value
     * @param values the values, in the order of the route; none may be null or empty
     * @return the route with every value in place
     * @throws IllegalArgumentException when a value is missing or left over
     */
    public static String path(String template, Object... values) {
        Object[] given = values == null ? new Object[] {null} : values;
        Matcher placeholder = PLACEHOLDER.matcher(template);
        StringBuilder route = new StringBuilder();
        int from = 0;
        int used = 0;
        while (placeholder.find()) {
            String value = used < given.length && given[used] != null ? String.valueOf(given[used]) : "";
            if (value.isEmpty()) {
                throw new IllegalArgumentException(
                        "The route " + template + " needs a value for " + placeholder.group());
            }
            route.append(template, from, placeholder.start())
                    .append(URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20"));
            from = placeholder.end();
            used++;
        }
        if (used != given.length) {
            throw new IllegalArgumentException(
                    "The route " + template + " takes " + used + " value(s), not " + given.length);
        }
        return route.append(template, from, template.length()).toString();
    }

    /** The address of the API from a server address: https://orkosi.com becomes https://orkosi.com/api/v1/public. */
    static String apiBase(String origin) {
        String clean = origin.replaceAll("/+$", "");
        if (!clean.startsWith("http://") && !clean.startsWith("https://")) {
            throw new IllegalArgumentException("The server address must start with http:// or https://: " + origin);
        }
        return clean.endsWith(API_PREFIX) ? clean : clean + API_PREFIX;
    }

    /**
     * Query parameters as the API reads them: null values are left out, a list of scalars repeats the key, anything
     * else (a map, a list of maps) is sent as one JSON string.
     */
    static String queryString(Map<String, Object> query) {
        if (query == null) {
            return "";
        }
        StringBuilder text = new StringBuilder();
        for (Map.Entry<String, Object> entry : query.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof JsonNode) {
                value = JSON.convertValue(value, Object.class);
            }
            if (value == null) {
                continue;
            }
            List<Object> items = listOf(value);
            if (items != null && items.stream().allMatch(Orkosi::isScalar)) {
                for (Object item : items) {
                    append(text, entry.getKey(), String.valueOf(item));
                }
            } else {
                append(text, entry.getKey(), isScalar(value) ? String.valueOf(value) : writeJson(value));
            }
        }
        return text.length() == 0 ? "" : "?" + text;
    }

    private static void append(StringBuilder text, String key, String value) {
        text.append(text.length() == 0 ? "" : "&")
                .append(URLEncoder.encode(key, StandardCharsets.UTF_8))
                .append('=')
                .append(URLEncoder.encode(value, StandardCharsets.UTF_8));
    }

    /** A value that is written as it reads: text, a number, a boolean, an enum constant, a date or a UUID. */
    private static boolean isScalar(Object value) {
        return value instanceof CharSequence
                || value instanceof Number
                || value instanceof Boolean
                || value instanceof Character
                || value instanceof Enum<?>
                || value instanceof TemporalAccessor
                || value instanceof UUID;
    }

    /** The items of a collection or an array, or null for any other value. */
    private static List<Object> listOf(Object value) {
        if (value instanceof Collection) {
            return new ArrayList<>((Collection<?>) value);
        }
        if (!value.getClass().isArray()) {
            return null;
        }
        List<Object> items = new ArrayList<>();
        for (int i = 0; i < Array.getLength(value); i++) {
            items.add(Array.get(value, i));
        }
        return items;
    }

    private static String writeJson(Object value) {
        try {
            return JSON.writeValueAsString(value);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException(
                    "A " + value.getClass().getName() + " cannot be written as JSON: " + e.getOriginalMessage(), e);
        }
    }

    /** The JSON of an answer, or null when it has no content or is not JSON (a gateway's HTML or plain text). */
    private static JsonNode parseJson(String text) {
        if (text.trim().isEmpty()) {
            return null;
        }
        try {
            JsonNode json = JSON.readTree(text);
            return json == null || json.isMissingNode() || json.isNull() ? null : json;
        } catch (JsonProcessingException e) {
            return null;
        }
    }

    private static JsonNode readAnswer(Transport.Response response, String verb, String route) {
        String text = response.getBody() == null ? "" : response.getBody();
        JsonNode json = parseJson(text);
        int status = response.getStatus();
        if (status >= 200 && status < 300) {
            return json;
        }
        // The public API answers { error, code }; a gateway in front of it may answer { error: { message, code } }
        // or text.
        JsonNode error = json == null ? null : json.get("error");
        JsonNode nested = error != null && error.isObject() ? error : null;
        String message = firstSet(textOf(nested, "message"), textOf(json, "error"), reason(status));
        String code = firstSet(textOf(nested, "code"), textOf(json, "code"));
        JsonNode body = json != null ? json : text.isEmpty() ? null : TextNode.valueOf(text);
        String requestId = response.getHeader("X-Request-Id");
        throw new OrkosiException(verb + " " + route + ": " + status + " " + message, status, code, body, requestId);
    }

    /** The text of a JSON string, number or boolean held under a name; null for anything else. */
    private static String textOf(JsonNode json, String name) {
        JsonNode node = json == null ? null : json.get(name);
        return node != null && node.isValueNode() && !node.isNull() ? node.asText() : null;
    }

    /** The first value that is not null and not blank, trimmed; null when there is none. */
    private static String firstSet(String... values) {
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                return value.trim();
            }
        }
        return null;
    }

    /** What a status means, for the message of an answer that does not say. */
    private static String reason(int status) {
        switch (status) {
            case 400:
                return "Bad Request";
            case 401:
                return "Unauthorized";
            case 403:
                return "Forbidden";
            case 404:
                return "Not Found";
            case 429:
                return "Too Many Requests";
            case 500:
                return "Internal Server Error";
            case 502:
                return "Bad Gateway";
            case 503:
                return "Service Unavailable";
            case 504:
                return "Gateway Timeout";
            default:
                return "request failed";
        }
    }

    /**
     * How long to wait before the next attempt: the Retry-After header in seconds when the answer carries one, else
     * half a second doubling with each attempt, never more than 30 seconds.
     */
    static long retryWait(Transport.Response response, int attempt) {
        double wait = 500 * Math.pow(2, attempt);
        String header = response == null ? null : response.getHeader("Retry-After");
        if (header != null && !header.trim().isEmpty()) {
            try {
                double seconds = Double.parseDouble(header.trim());
                if (!Double.isNaN(seconds) && !Double.isInfinite(seconds)) {
                    wait = seconds * 1000;
                }
            } catch (NumberFormatException e) {
                // Retry-After as a date: keep the doubling wait.
            }
        }
        return (long) Math.min(Math.max(wait, 0), MAX_RETRY_WAIT_MS);
    }

    private void pause(long millis, String verb, String route) {
        try {
            sleeper.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new OrkosiConnectionException(verb + " " + route + ": interrupted while waiting to retry", e);
        }
    }

    /** The wait between two attempts. The default is {@code Thread.sleep}; a test passes its own to wait no time. */
    @FunctionalInterface
    public interface Sleeper {
        /**
         * Waits before the next attempt.
         *
         * @param millis how long to wait, in milliseconds
         * @throws InterruptedException when the thread was interrupted while it waited
         */
        void sleep(long millis) throws InterruptedException;
    }

    /** The options of a client. Every one has a default, so {@code Orkosi.builder().build()} is a working client. */
    public static final class Builder {
        private String apiKey;
        private String baseUrl;
        private Duration timeout = Duration.ofSeconds(60);
        private int maxRetries = 2;
        private Transport transport;
        private Sleeper sleeper;
        private UnaryOperator<String> env = System::getenv;

        private Builder() {}

        /**
         * The API key. Default: the environment variable {@code ORKOSI_API_KEY}.
         *
         * @param apiKey the key, which looks like {@code ak_...}
         * @return this builder
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        /**
         * The server address. Default: the environment variable {@code ORKOSI_API_URL}, then
         * {@code https://orkosi.com}. It is an origin: {@code /api/v1/public} is added unless the address already
         * ends with it.
         *
         * @param baseUrl the address, starting with {@code http://} or {@code https://}
         * @return this builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /**
         * The time one attempt may take. Default: 60 seconds.
         *
         * @param timeout a duration above zero
         * @return this builder
         */
        public Builder timeout(Duration timeout) {
            if (timeout == null || timeout.isZero() || timeout.isNegative()) {
                throw new IllegalArgumentException("The timeout must be above zero");
            }
            this.timeout = timeout;
            return this;
        }

        /**
         * How many times a call is repeated. Default: 2. A rate limit (429) is repeated for any call; an unreachable
         * gateway (502, 503, 504) or a network failure only for a read (GET), so a write is never sent twice.
         *
         * @param maxRetries zero or more
         * @return this builder
         */
        public Builder maxRetries(int maxRetries) {
            if (maxRetries < 0) {
                throw new IllegalArgumentException("The number of retries cannot be negative");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * What sends the calls. Default: the HTTP client of the Java standard library.
         *
         * @param transport your own transport, or null for the default
         * @return this builder
         */
        public Builder transport(Transport transport) {
            this.transport = transport;
            return this;
        }

        /**
         * What waits between two attempts. Default: {@code Thread.sleep}.
         *
         * @param sleeper your own wait, or null for the default
         * @return this builder
         */
        public Builder sleeper(Sleeper sleeper) {
            this.sleeper = sleeper;
            return this;
        }

        /** Where the environment variables are read from: a test passes its own. */
        Builder env(UnaryOperator<String> env) {
            this.env = env;
            return this;
        }

        /**
         * Creates the client.
         *
         * @return a client with these options
         * @throws IllegalArgumentException when the server address is not an http or https address
         */
        public Orkosi build() {
            return new Orkosi(this);
        }
    }
}
