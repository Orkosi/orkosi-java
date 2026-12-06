// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.OrkosiApi;

/**
 * The meta area of the API.
 *
 * <p>Reached through <code>orkosi.meta()</code>.
 */
public final class MetaResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.meta()</code>.
     *
     * @param client the client that sends the calls
     */
    public MetaResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * This document.
     *
     * <p><code>GET /openapi.json</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode openapi() {
        return client.request("GET", "/openapi.json", null, null, false);
    }

    /**
     * API health.
     *
     * <p><code>GET /health</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode health() {
        return client.request("GET", "/health", null, null, false);
    }
}
