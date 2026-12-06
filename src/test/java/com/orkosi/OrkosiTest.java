package com.orkosi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

/** The contract of the library, checked without a network: a fake transport answers every call. */
class OrkosiTest {
    private static final ObjectMapper JSON = new ObjectMapper();

    /** A transport that records what it was asked and answers from a queue; the last answer repeats. */
    private static final class FakeTransport implements Transport {
        final List<Request> calls = new ArrayList<>();
        private final Deque<Object> answers = new ArrayDeque<>();

        FakeTransport(Object... answers) {
            this.answers.addAll(Arrays.asList(answers));
        }

        @Override
        public Response send(Request request) throws IOException {
            calls.add(request);
            Object next = answers.size() > 1 ? answers.removeFirst() : answers.peekFirst();
            if (next instanceof IOException) {
                throw (IOException) next;
            }
            return (Response) next;
        }

        Request last() {
            return calls.get(calls.size() - 1);
        }
    }

    /** The waits the client asked for between attempts, in milliseconds; no time passes. */
    private final List<Long> waits = new ArrayList<>();

    private static Transport.Response answer(int status, String body, String... headers) {
        Map<String, String> byName = new LinkedHashMap<>();
        for (int i = 0; i < headers.length; i += 2) {
            byName.put(headers[i], headers[i + 1]);
        }
        return new Transport.Response(status, byName, body);
    }

    private static Transport.Response ok() {
        return answer(200, "{\"data\":{}}");
    }

    /** A builder with a key, the fake transport, no waiting and no environment. */
    private Orkosi.Builder builder(FakeTransport transport) {
        return Orkosi.builder().apiKey("ak_test").transport(transport).sleeper(waits::add).env(name -> null);
    }

    private Orkosi client(FakeTransport transport) {
        return builder(transport).build();
    }

    private static JsonNode json(String text) throws IOException {
        return JSON.readTree(text);
    }

    /** The query of an address, decoded: every value of every key, in order. */
    private static Map<String, List<String>> queryOf(String url) {
        Map<String, List<String>> query = new LinkedHashMap<>();
        int mark = url.indexOf('?');
        if (mark < 0) {
            return query;
        }
        for (String pair : url.substring(mark + 1).split("&")) {
            String[] parts = pair.split("=", 2);
            query.computeIfAbsent(URLDecoder.decode(parts[0], StandardCharsets.UTF_8), key -> new ArrayList<>())
                    .add(URLDecoder.decode(parts[1], StandardCharsets.UTF_8));
        }
        return query;
    }

    @Test
    void aCallCarriesTheKeyTheLibraryNameAndTheRouteUnderThePrefix() throws IOException {
        FakeTransport transport = new FakeTransport(answer(200, "{\"data\":{\"plan\":\"free\"}}"));
        JsonNode answer = client(transport).account().me();
        assertEquals(json("{\"data\":{\"plan\":\"free\"}}"), answer);

        Transport.Request call = transport.calls.get(0);
        assertEquals("https://orkosi.com/api/v1/public/me", call.getUrl());
        assertEquals("GET", call.getMethod());
        assertEquals("Bearer ak_test", call.getHeaders().get("Authorization"));
        assertEquals("application/json", call.getHeaders().get("Accept"));
        assertTrue(call.getHeaders().get("User-Agent").matches("^orkosi-java/\\d+\\.\\d+\\.\\d+$"));
        assertEquals("orkosi-java/" + Version.VERSION, call.getHeaders().get("User-Agent"));
        assertNull(call.getBody());
        assertFalse(call.getHeaders().containsKey("Content-Type"));
        assertEquals(Duration.ofSeconds(60), call.getTimeout());
    }

    @Test
    void pathValuesAreEncodedAndTheBodyIsJson() throws IOException {
        FakeTransport transport = new FakeTransport(ok());
        Orkosi orkosi = client(transport);

        orkosi.products().updateProduct("a/b c", Map.of("name", "Shop"));
        assertEquals("https://orkosi.com/api/v1/public/products/a%2Fb%20c", transport.last().getUrl());
        assertEquals("PATCH", transport.last().getMethod());
        assertEquals("application/json", transport.last().getHeaders().get("Content-Type"));
        assertEquals(json("{\"name\":\"Shop\"}"), json(transport.last().getBody()));

        orkosi.products().getProduct(9);
        assertEquals("https://orkosi.com/api/v1/public/products/9", transport.last().getUrl());

        orkosi.ads().updateAdSet(4, "s\u00e9t?", JSON.createObjectNode().put("daily_budget", 25));
        assertEquals(
                "https://orkosi.com/api/v1/public/ads/campaigns/4/adsets/s%C3%A9t%3F", transport.last().getUrl());
        assertEquals(json("{\"daily_budget\":25}"), json(transport.last().getBody()));

        orkosi.tasks().createTask(new NewTask());
        assertEquals("POST", transport.last().getMethod());
        assertEquals(json("{\"product_id\":7,\"title\":\"Add a pricing page\"}"), json(transport.last().getBody()));
    }

    /** Any object Jackson can write is a body. */
    public static final class NewTask {
        public final int product_id = 7;
        public final String title = "Add a pricing page";
    }

    @Test
    void theQueryFollowsTheThreeRules() {
        FakeTransport transport = new FakeTransport(ok());
        Orkosi orkosi = client(transport);

        Map<String, Object> query = new LinkedHashMap<>();
        query.put("limit", 5);
        query.put("status", null);
        query.put("archived", false);
        query.put("tag", List.of("a", "b"));
        query.put("filters", List.of(Map.of("dim", "page")));
        orkosi.products().listProducts(query);
        assertEquals(
                "https://orkosi.com/api/v1/public/products"
                        + "?limit=5&archived=false&tag=a&tag=b&filters=%5B%7B%22dim%22%3A%22page%22%7D%5D",
                transport.last().getUrl());
        Map<String, List<String>> sent = queryOf(transport.last().getUrl());
        assertEquals(List.of("5"), sent.get("limit"));
        assertFalse(sent.containsKey("status"));
        assertEquals(List.of("false"), sent.get("archived"));
        assertEquals(List.of("a", "b"), sent.get("tag"));
        assertEquals(List.of("[{\"dim\":\"page\"}]"), sent.get("filters"));

        // An array repeats the key like a list, a map is one JSON string, a date is written as it reads, and JSON
        // nodes follow the same rules as plain values.
        Map<String, Object> more = new LinkedHashMap<>();
        more.put("period", "30 d&more");
        more.put("tag", new String[] {"x", "y"});
        more.put("ids", new int[] {1, 2});
        more.put("filters", Map.of("dim", "page"));
        more.put("from", LocalDate.of(2026, 1, 31));
        more.put("compare", JSON.createArrayNode().add("a").add("b"));
        more.put("empty", List.of());
        orkosi.products().getProductAnalytics(42, more);
        assertEquals(
                "https://orkosi.com/api/v1/public/products/42/analytics"
                        + "?period=30+d%26more&tag=x&tag=y&ids=1&ids=2&filters=%7B%22dim%22%3A%22page%22%7D"
                        + "&from=2026-01-31&compare=a&compare=b",
                transport.last().getUrl());
        assertEquals(List.of("30 d&more"), queryOf(transport.last().getUrl()).get("period"));

        // The query is the last argument and can be left out, or be null.
        orkosi.products().listProducts();
        assertEquals("https://orkosi.com/api/v1/public/products", transport.last().getUrl());
        orkosi.products().getProductAnalytics(42, null);
        assertEquals("https://orkosi.com/api/v1/public/products/42/analytics", transport.last().getUrl());
        orkosi.bookings().createBookingAppointment(Map.of("service_id", 3), Map.of("product_id", 7));
        assertEquals("https://orkosi.com/api/v1/public/bookings/appointments?product_id=7", transport.last().getUrl());
        assertEquals("{\"service_id\":3}", transport.last().getBody());
        orkosi.bookings().createBookingAppointment(Map.of("service_id", 3));
        assertEquals("https://orkosi.com/api/v1/public/bookings/appointments", transport.last().getUrl());
    }

    @Test
    void signupNeedsNoKeyAndEveryOtherCallRefusesToLeaveWithoutOne() {
        FakeTransport transport = new FakeTransport(answer(201, "{\"data\":{\"api_key\":\"ak_new\"}}"));
        Orkosi orkosi = builder(transport).apiKey("").build();

        OrkosiException refused = assertThrows(OrkosiException.class, () -> orkosi.account().me());
        assertEquals("NO_API_KEY", refused.getCode());
        assertEquals(0, refused.getStatus());
        assertEquals(0, transport.calls.size());

        JsonNode created = orkosi.account().signup(Map.of("email", "ada@example.com"));
        assertEquals("ak_new", created.get("data").get("api_key").asText());
        assertEquals("https://orkosi.com/api/v1/public/signup", transport.last().getUrl());
        assertEquals("POST", transport.last().getMethod());
        assertFalse(transport.last().getHeaders().containsKey("Authorization"));
    }

    @Test
    void theKeyAndTheServerDefaultToTheEnvironmentAndAnOptionWins() {
        Map<String, String> env = Map.of("ORKOSI_API_KEY", "ak_env", "ORKOSI_API_URL", "http://localhost:4000");
        FakeTransport transport = new FakeTransport(ok());

        Orkosi.builder().transport(transport).env(env::get).build().account().me();
        assertEquals("http://localhost:4000/api/v1/public/me", transport.last().getUrl());
        assertEquals("Bearer ak_env", transport.last().getHeaders().get("Authorization"));

        Orkosi explicit = Orkosi.builder()
                .apiKey("ak_option")
                .baseUrl("https://example.test")
                .transport(transport)
                .env(env::get)
                .build();
        explicit.account().me();
        assertEquals("https://example.test/api/v1/public/me", transport.last().getUrl());
        assertEquals("Bearer ak_option", transport.last().getHeaders().get("Authorization"));

        assertTrue(new Orkosi("ak_test").getBaseUrl().endsWith("/api/v1/public"));
        assertThrows(IllegalArgumentException.class, () -> Orkosi.builder().baseUrl("localhost:3000").build());
    }

    @Test
    void anErrorAnswerBecomesAnOrkosiExceptionWithTheStatusTheCodeAndTheRequestId()
            throws IOException, ClassNotFoundException {
        String body = "{\"error\":\"Product not found\",\"code\":\"NOT_FOUND\"}";
        FakeTransport transport = new FakeTransport(answer(404, body, "x-request-id", "req_1"));
        OrkosiException error =
                assertThrows(OrkosiException.class, () -> client(transport).products().getProduct(9));
        assertEquals(404, error.getStatus());
        assertEquals("NOT_FOUND", error.getCode());
        assertEquals("req_1", error.getRequestId());
        assertEquals(json(body), error.getBody());
        assertEquals("GET /products/9: 404 Product not found", error.getMessage());
        assertFalse(error instanceof OrkosiConnectionException);

        // A gateway in front of the API may nest the error, or answer text that is not JSON.
        FakeTransport nested =
                new FakeTransport(answer(401, "{\"error\":{\"message\":\"Bad token\",\"code\":\"UNAUTHORIZED\"}}"));
        OrkosiException denied = assertThrows(OrkosiException.class, () -> client(nested).account().me());
        assertEquals(401, denied.getStatus());
        assertEquals("UNAUTHORIZED", denied.getCode());
        assertEquals("GET /me: 401 Bad token", denied.getMessage());
        assertNull(denied.getRequestId());

        FakeTransport text = new FakeTransport(answer(404, "404 page not found"));
        OrkosiException plain = assertThrows(OrkosiException.class, () -> client(text).account().me());
        assertNull(plain.getCode());
        assertTrue(plain.getBody().isTextual());
        assertEquals("404 page not found", plain.getBody().asText());
        assertEquals("GET /me: 404 Not Found", plain.getMessage());

        FakeTransport empty = new FakeTransport(answer(500, null));
        OrkosiException silent = assertThrows(OrkosiException.class, () -> client(empty).tasks().cancelTask(3));
        assertEquals(500, silent.getStatus());
        assertNull(silent.getBody());
        assertEquals("DELETE /tasks/3: 500 Internal Server Error", silent.getMessage());

        // Like every Java exception it can be written and read back, with its fields.
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(error);
        }
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            OrkosiException copy = (OrkosiException) in.readObject();
            assertEquals(404, copy.getStatus());
            assertEquals("req_1", copy.getRequestId());
            assertEquals(json(body), copy.getBody());
        }
    }

    @Test
    void aRateLimitIsWaitedOutAndRepeatedForAnyMethodUpToMaxRetries() throws IOException {
        String limited = "{\"error\":\"Slow down\",\"code\":\"RATE_LIMITED\"}";
        FakeTransport first = new FakeTransport(
                answer(429, limited, "Retry-After", "3"), answer(201, "{\"data\":{\"id\":1}}"));
        assertEquals(json("{\"data\":{\"id\":1}}"), client(first).tasks().createTask(Map.of("title", "x")));
        assertEquals(2, first.calls.size());
        assertEquals(List.of(3000L), waits);

        waits.clear();
        FakeTransport always = new FakeTransport(answer(429, limited, "retry-after", "0"));
        OrkosiException error = assertThrows(
                OrkosiException.class,
                () -> builder(always).maxRetries(1).build().tasks().createTask(Map.of("title", "x")));
        assertEquals(429, error.getStatus());
        assertEquals("RATE_LIMITED", error.getCode());
        assertEquals(2, always.calls.size());
        assertEquals(List.of(0L), waits);

        // Without the header the wait is half a second, doubling; with it, never more than 30 seconds.
        waits.clear();
        FakeTransport silent = new FakeTransport(answer(429, limited));
        assertThrows(OrkosiException.class, () -> client(silent).tasks().createTask(Map.of("title", "x")));
        assertEquals(3, silent.calls.size());
        assertEquals(List.of(500L, 1000L), waits);
        assertEquals(30000L, Orkosi.retryWait(answer(429, limited, "Retry-After", "120"), 0));
        assertEquals(30000L, Orkosi.retryWait(null, 12));
        assertEquals(2000L, Orkosi.retryWait(answer(429, limited, "Retry-After", "Wed, 21 Oct 2026 07:28:00 GMT"), 2));

        FakeTransport never = new FakeTransport(answer(429, limited));
        assertThrows(
                OrkosiException.class,
                () -> builder(never).maxRetries(0).build().tasks().createTask(Map.of("title", "x")));
        assertEquals(1, never.calls.size());
    }

    @Test
    void anUnreachableGatewayIsRepeatedForAReadAndNeverForAWrite() throws IOException {
        Transport.Response down = answer(503, "upstream down", "Retry-After", "0");
        FakeTransport read = new FakeTransport(down, answer(200, "{\"data\":[]}"));
        assertEquals(json("{\"data\":[]}"), client(read).products().listProducts());
        assertEquals(2, read.calls.size());
        assertEquals(List.of(0L), waits);

        waits.clear();
        FakeTransport write = new FakeTransport(down);
        OrkosiException error = assertThrows(
                OrkosiException.class, () -> client(write).products().createProduct(Map.of("name", "x")));
        assertEquals(503, error.getStatus());
        assertEquals("upstream down", error.getBody().asText());
        assertEquals(1, write.calls.size());
        assertEquals(List.of(), waits);

        for (int status : new int[] {502, 504}) {
            FakeTransport gateway = new FakeTransport(answer(status, ""), ok());
            assertNotNull(client(gateway).tasks().getTask(1));
            assertEquals(2, gateway.calls.size());
        }
    }

    @Test
    void aNetworkFailureIsAConnectionErrorRaisedOnceForAWriteAndRepeatedForARead() {
        IOException refused = new IOException("connection refused");
        FakeTransport write = new FakeTransport(refused);
        OrkosiConnectionException error = assertThrows(
                OrkosiConnectionException.class, () -> client(write).tasks().createTask(Map.of("title", "x")));
        assertInstanceOf(OrkosiException.class, error);
        assertEquals(0, error.getStatus());
        assertEquals("CONNECTION_ERROR", error.getCode());
        assertEquals("POST /tasks: connection refused", error.getMessage());
        assertSame(refused, error.getCause());
        assertEquals(1, write.calls.size());
        assertEquals(List.of(), waits);

        FakeTransport read = new FakeTransport(refused, ok());
        assertNotNull(client(read).tasks().listTasks());
        assertEquals(2, read.calls.size());
        assertEquals(List.of(500L), waits);

        FakeTransport gone = new FakeTransport(refused);
        assertThrows(OrkosiConnectionException.class, () -> client(gone).tasks().listTasks());
        assertEquals(3, gone.calls.size());
    }

    @Test
    void theServerAddressIsAnOptionWithOrWithoutThePrefixAndAnEmptyAnswerIsNull() {
        FakeTransport transport = new FakeTransport(answer(204, null));
        assertNull(builder(transport).baseUrl("http://localhost:3000/").build().meta().health());
        assertEquals("http://localhost:3000/api/v1/public/health", transport.last().getUrl());
        assertFalse(transport.last().getHeaders().containsKey("Authorization"));

        Orkosi prefixed = builder(transport).baseUrl("http://localhost:3000/api/v1/public").build();
        assertEquals("http://localhost:3000/api/v1/public", prefixed.getBaseUrl());
        assertNull(prefixed.request("GET", "/me", null, null));
        assertEquals("http://localhost:3000/api/v1/public/me", transport.last().getUrl());

        FakeTransport blank = new FakeTransport(answer(200, ""));
        assertNull(client(blank).tasks().cancelTask(1));
    }

    @Test
    void theGenericCallReachesAnyRoute() {
        FakeTransport transport = new FakeTransport(ok());
        Orkosi orkosi = client(transport);

        orkosi.request("get", Orkosi.path("/things/{id}/parts/{part}", "a b", 2), Map.of("limit", 1), null);
        assertEquals("GET", transport.last().getMethod());
        assertEquals("https://orkosi.com/api/v1/public/things/a%20b/parts/2?limit=1", transport.last().getUrl());
        assertEquals("Bearer ak_test", transport.last().getHeaders().get("Authorization"));

        orkosi.request("POST", "/things", null, Map.of("name", "x"), false);
        assertEquals("{\"name\":\"x\"}", transport.last().getBody());
        assertFalse(transport.last().getHeaders().containsKey("Authorization"));

        assertThrows(IllegalArgumentException.class, () -> Orkosi.path("/things/{id}", (Object) null));
        assertThrows(IllegalArgumentException.class, () -> Orkosi.path("/things/{id}", ""));
        assertThrows(IllegalArgumentException.class, () -> Orkosi.path("/things/{id}", 1, 2));
        assertThrows(IllegalArgumentException.class, () -> orkosi.products().getProduct(null));
    }

    @Test
    void everyAreaOfTheApiIsOnTheClient() throws ReflectiveOperationException {
        FakeTransport transport = new FakeTransport(ok());
        Orkosi orkosi = client(transport);
        for (Object area : Arrays.asList(
                orkosi.account(),
                orkosi.products(),
                orkosi.tasks(),
                orkosi.social(),
                orkosi.ads(),
                orkosi.billing(),
                orkosi.tools(),
                orkosi.bookings())) {
            assertNotNull(area);
        }
        int areas = 0;
        for (Method accessor : OrkosiApi.class.getDeclaredMethods()) {
            if (accessor.getReturnType().getName().startsWith("com.orkosi.resources.")) {
                assertNotNull(accessor.invoke(orkosi), accessor.getName());
                areas++;
            }
        }
        assertTrue(areas >= 8, areas + " areas");

        orkosi.social().createSocialPost(Map.of("content", "We are live", "platforms", List.of("linkedin")));
        assertEquals("https://orkosi.com/api/v1/public/social/posts", transport.last().getUrl());

        // A body the route does not require can be left out.
        orkosi.protocols().runProtocol(7);
        assertEquals("POST", transport.last().getMethod());
        assertEquals("https://orkosi.com/api/v1/public/protocols/7/run", transport.last().getUrl());
        assertNull(transport.last().getBody());
        assertFalse(transport.last().getHeaders().containsKey("Content-Type"));
    }

    @Test
    void theVersionOfTheLibraryIsTheVersionOfTheManifest() throws IOException {
        String pom = new String(Files.readAllBytes(Paths.get("pom.xml")), StandardCharsets.UTF_8);
        Matcher version =
                Pattern.compile("<artifactId>orkosi-java</artifactId>\\s*<version>([^<]+)</version>").matcher(pom);
        assertTrue(version.find());
        assertEquals(Version.VERSION, version.group(1));
        assertTrue(Version.API_VERSION.matches("^\\d+\\.\\d+\\.\\d+$"));
    }
}
