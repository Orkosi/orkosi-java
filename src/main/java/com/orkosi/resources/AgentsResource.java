// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The agents area of the API.
 *
 * <p>Reached through <code>orkosi.agents()</code>.
 */
public final class AgentsResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.agents()</code>.
     *
     * @param client the client that sends the calls
     */
    public AgentsResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * List agents.
     *
     * <p><code>GET /agents</code>
     *
     * <p>Query: limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAgents(Map<String, Object> query) {
        return client.request("GET", "/agents", query, null);
    }

    /**
     * List agents.
     *
     * <p><code>GET /agents</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAgents() {
        return listAgents(null);
    }

    /**
     * Create a agent.
     *
     * <p><code>POST /agents</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createAgent(Object body) {
        return client.request("POST", "/agents", null, body);
    }

    /**
     * Get a agent.
     *
     * <p><code>GET /agents/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAgent(Object id) {
        return client.request("GET", Orkosi.path("/agents/{id}", id), null, null);
    }

    /**
     * Update a agent.
     *
     * <p><code>PATCH /agents/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateAgent(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/agents/{id}", id), null, body);
    }

    /**
     * Archive a agent.
     *
     * <p><code>DELETE /agents/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode deleteAgent(Object id) {
        return client.request("DELETE", Orkosi.path("/agents/{id}", id), null, null);
    }
}
