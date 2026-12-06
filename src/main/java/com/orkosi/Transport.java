package com.orkosi;

import java.io.IOException;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * The one place an HTTP call is made. The client builds a {@link Request}, the transport sends it and hands back the
 * {@link Response}, whatever its status. The default transport uses {@code java.net.http.HttpClient}; pass your own to
 * {@link Orkosi.Builder#transport(Transport)} to go through a proxy, to record calls or to test without a network.
 */
@FunctionalInterface
public interface Transport {
    /**
     * Sends one request and reads the whole answer.
     *
     * @param request the call to send
     * @return the answer of the server, for any status
     * @throws IOException when no answer arrived: the network failed or the timeout of the request ran out
     * @throws InterruptedException when the thread was interrupted while it waited
     */
    Response send(Request request) throws IOException, InterruptedException;

    /** One HTTP call as the client wants it sent. */
    final class Request {
        private final String method;
        private final String url;
        private final Map<String, String> headers;
        private final String body;
        private final Duration timeout;

        /**
         * Creates a request.
         *
         * @param method GET, POST, PATCH, PUT or DELETE
         * @param url the full address, query string included
         * @param headers the headers to send
         * @param body the JSON text to send, or null for none
         * @param timeout how long to wait for the answer
         */
        public Request(String method, String url, Map<String, String> headers, String body, Duration timeout) {
            this.method = Objects.requireNonNull(method, "method");
            this.url = Objects.requireNonNull(url, "url");
            this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(headers));
            this.body = body;
            this.timeout = Objects.requireNonNull(timeout, "timeout");
        }

        /**
         * The HTTP method.
         *
         * @return GET, POST, PATCH, PUT or DELETE
         */
        public String getMethod() {
            return method;
        }

        /**
         * The address to call.
         *
         * @return the full address, query string included
         */
        public String getUrl() {
            return url;
        }

        /**
         * The headers to send.
         *
         * @return the headers, in the order they were set
         */
        public Map<String, String> getHeaders() {
            return headers;
        }

        /**
         * The body to send.
         *
         * @return the JSON text, or null when the call has no body
         */
        public String getBody() {
            return body;
        }

        /**
         * The time one attempt may take.
         *
         * @return how long to wait for the answer
         */
        public Duration getTimeout() {
            return timeout;
        }
    }

    /** The answer of the server to one request. */
    final class Response {
        private final int status;
        private final Map<String, String> headers;
        private final String body;

        /**
         * Creates an answer.
         *
         * @param status the HTTP status
         * @param headers the headers of the answer, or null for none; names are matched without regard to case
         * @param body the text of the answer, or null when it has none
         */
        public Response(int status, Map<String, String> headers, String body) {
            Map<String, String> byName = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
            if (headers != null) {
                byName.putAll(headers);
            }
            this.status = status;
            this.headers = Collections.unmodifiableMap(byName);
            this.body = body;
        }

        /**
         * The HTTP status.
         *
         * @return the status, for example 200 or 404
         */
        public int getStatus() {
            return status;
        }

        /**
         * The headers of the answer.
         *
         * @return the headers; a lookup ignores the case of the name
         */
        public Map<String, String> getHeaders() {
            return headers;
        }

        /**
         * One header of the answer.
         *
         * @param name the name of the header, in any case
         * @return its value, or null when the answer does not carry it
         */
        public String getHeader(String name) {
            return headers.get(name);
        }

        /**
         * The body of the answer.
         *
         * @return the text, or null when the answer has none
         */
        public String getBody() {
            return body;
        }
    }
}
