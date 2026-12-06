package com.orkosi;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/** The default transport: the HTTP client of the Java standard library. */
final class HttpTransport implements Transport {
    private final HttpClient client;

    /** Creates the transport; opening a connection may take as long as one attempt. */
    HttpTransport(Duration connectTimeout) {
        // HTTP/1.1 on purpose: one short call at a time gains nothing from HTTP/2, and a server that closes an
        // HTTP/2 connection between two calls surfaces in this client as a failed request.
        this.client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(connectTimeout)
                .build();
    }

    @Override
    public Response send(Request request) throws IOException, InterruptedException {
        HttpRequest.Builder builder;
        try {
            builder = HttpRequest.newBuilder(URI.create(request.getUrl())).timeout(request.getTimeout());
        } catch (IllegalArgumentException e) {
            throw new IOException("not an address this client can call: " + request.getUrl(), e);
        }
        request.getHeaders().forEach(builder::header);
        String body = request.getBody();
        builder.method(
                request.getMethod(),
                body == null
                        ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8));

        // The timeout of the request covers the wait for the headers; the wait below covers the body as well, so
        // one attempt never takes longer than the timeout.
        long millis = request.getTimeout().toMillis();
        CompletableFuture<HttpResponse<String>> pending =
                client.sendAsync(builder.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        HttpResponse<String> answer;
        try {
            answer = pending.get(millis, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            pending.cancel(true);
            throw new HttpTimeoutException("no answer within " + millis + " ms");
        } catch (InterruptedException e) {
            pending.cancel(true);
            throw e;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause() == null ? e : e.getCause();
            if (cause instanceof HttpTimeoutException) {
                throw new HttpTimeoutException("no answer within " + millis + " ms");
            }
            throw new IOException(describe(cause), cause);
        }

        Map<String, String> headers = new LinkedHashMap<>();
        answer.headers().map().forEach((name, values) -> headers.put(name, String.join(", ", values)));
        return new Response(answer.statusCode(), headers, answer.body());
    }

    /** What went wrong in words: some network failures of the JDK carry no message, only their class. */
    private static String describe(Throwable cause) {
        String message = cause.getMessage();
        return message == null || message.isEmpty() ? cause.getClass().getSimpleName() : message;
    }
}
