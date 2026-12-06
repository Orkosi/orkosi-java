// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.OrkosiApi;

/**
 * Model Context Protocol transport.
 *
 * <p>Reached through <code>orkosi.mcp()</code>.
 */
public final class McpResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.mcp()</code>.
     *
     * @param client the client that sends the calls
     */
    public McpResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * Transport note: this server answers POST only (no server-sent events).
     *
     * <p><code>GET /mcp</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode mcpInfo() {
        return client.request("GET", "/mcp", null, null, false);
    }

    /**
     * Model Context Protocol endpoint (Streamable HTTP, stateless).
     *
     * <p><code>POST /mcp</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode mcp(Object body) {
        return client.request("POST", "/mcp", null, body);
    }
}
