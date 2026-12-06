// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The protocols area of the API.
 *
 * <p>Reached through <code>orkosi.protocols()</code>.
 */
public final class ProtocolsResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.protocols()</code>.
     *
     * @param client the client that sends the calls
     */
    public ProtocolsResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * List protocols.
     *
     * <p><code>GET /protocols</code>
     *
     * <p>Query: limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listProtocols(Map<String, Object> query) {
        return client.request("GET", "/protocols", query, null);
    }

    /**
     * List protocols.
     *
     * <p><code>GET /protocols</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listProtocols() {
        return listProtocols(null);
    }

    /**
     * Create a protocol.
     *
     * <p><code>POST /protocols</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createProtocol(Object body) {
        return client.request("POST", "/protocols", null, body);
    }

    /**
     * Get a protocol.
     *
     * <p><code>GET /protocols/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProtocol(Object id) {
        return client.request("GET", Orkosi.path("/protocols/{id}", id), null, null);
    }

    /**
     * Run a protocol.
     *
     * <p><code>POST /protocols/{id}/run</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write, or null to send none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode runProtocol(Object id, Object body) {
        return client.request("POST", Orkosi.path("/protocols/{id}/run", id), null, body);
    }

    /**
     * Run a protocol.
     *
     * <p><code>POST /protocols/{id}/run</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode runProtocol(Object id) {
        return runProtocol(id, null);
    }
}
