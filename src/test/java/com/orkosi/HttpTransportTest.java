package com.orkosi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The default transport, checked against an HTTP server of the JDK on the loopback address: still no network, but
 * real sockets, so the headers, the body, the statuses and the timeout are the ones a real call has.
 */
class HttpTransportTest {
    private HttpServer server;
    private final List<String> seen = Collections.synchronizedList(new ArrayList<>());

    @BeforeEach
    void start() throws IOException {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/api/v1/public/", exchange -> {
            String sent = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            seen.add(exchange.getRequestMethod()
                    + " " + exchange.getRequestURI()
                    + " auth=" + exchange.getRequestHeaders().getFirst("Authorization")
                    + " agent=" + exchange.getRequestHeaders().getFirst("User-Agent")
                    + " type=" + exchange.getRequestHeaders().getFirst("Content-Type")
                    + " body=" + sent);
            String route = exchange.getRequestURI().getPath();
            int status = 200;
            String answer = "{\"data\":{\"name\":\"caf\u00e9\"}}";
            if (route.endsWith("/products/9")) {
                status = 404;
                answer = "{\"error\":\"Product not found\",\"code\":\"NOT_FOUND\"}";
                exchange.getResponseHeaders().add("X-Request-Id", "req_9");
            } else if (route.endsWith("/tasks/3")) {
                status = 204;
                answer = "";
            } else if (route.endsWith("/credits")) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            byte[] bytes = answer.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
            if (bytes.length > 0) {
                exchange.getResponseBody().write(bytes);
            }
            exchange.close();
        });
        server.start();
    }

    @AfterEach
    void stop() {
        server.stop(0);
    }

    private Orkosi.Builder builder() {
        return Orkosi.builder()
                .apiKey("ak_test")
                .baseUrl("http://127.0.0.1:" + server.getAddress().getPort())
                .maxRetries(0)
                .env(name -> null);
    }

    @Test
    void aCallGoesOverHttpAndTheAnswerComesBackAsJson() {
        Orkosi orkosi = builder().build();

        JsonNode answer = orkosi.products().updateProduct("a/b c", Map.of("name", "caf\u00e9"));
        assertEquals("caf\u00e9", answer.get("data").get("name").asText());
        assertEquals(
                "PATCH /api/v1/public/products/a%2Fb%20c auth=Bearer ak_test agent=orkosi-java/" + Version.VERSION
                        + " type=application/json body={\"name\":\"caf\u00e9\"}",
                seen.get(0));

        orkosi.products().listProducts(Map.of("limit", 5));
        assertEquals(
                "GET /api/v1/public/products?limit=5 auth=Bearer ak_test agent=orkosi-java/" + Version.VERSION
                        + " type=null body=",
                seen.get(1));

        orkosi.meta().health();
        assertTrue(seen.get(2).startsWith("GET /api/v1/public/health auth=null "), seen.get(2));

        assertNull(orkosi.tasks().cancelTask(3));
        assertTrue(seen.get(3).startsWith("DELETE /api/v1/public/tasks/3 "), seen.get(3));
    }

    @Test
    void anErrorAnswerKeepsItsStatusItsBodyAndItsRequestId() {
        OrkosiException error =
                assertThrows(OrkosiException.class, () -> builder().build().products().getProduct(9));
        assertEquals(404, error.getStatus());
        assertEquals("NOT_FOUND", error.getCode());
        assertEquals("req_9", error.getRequestId());
        assertEquals("GET /products/9: 404 Product not found", error.getMessage());
    }

    @Test
    void anAnswerThatDoesNotComeInTimeIsAConnectionError() {
        Orkosi orkosi = builder().timeout(Duration.ofMillis(200)).build();
        OrkosiConnectionException error =
                assertThrows(OrkosiConnectionException.class, () -> orkosi.billing().getCredits());
        assertEquals(0, error.getStatus());
        assertEquals("GET /credits: no answer within 200 ms", error.getMessage());
    }

    @Test
    void aServerThatIsNotThereIsAConnectionError() {
        int port = server.getAddress().getPort();
        server.stop(0);
        Orkosi orkosi = builder().baseUrl("http://127.0.0.1:" + port).build();
        OrkosiConnectionException error =
                assertThrows(OrkosiConnectionException.class, () -> orkosi.account().me());
        assertEquals("CONNECTION_ERROR", error.getCode());
        assertTrue(error.getMessage().startsWith("GET /me: "), error.getMessage());
    }
}
