// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The runs area of the API.
 *
 * <p>Reached through <code>orkosi.runs()</code>.
 */
public final class RunsResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.runs()</code>.
     *
     * @param client the client that sends the calls
     */
    public RunsResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * List agent runs.
     *
     * <p><code>GET /runs</code>
     *
     * <p>Query: limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listRuns(Map<String, Object> query) {
        return client.request("GET", "/runs", query, null);
    }

    /**
     * List agent runs.
     *
     * <p><code>GET /runs</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listRuns() {
        return listRuns(null);
    }

    /**
     * Get an agent run.
     *
     * <p><code>GET /runs/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getRun(Object id) {
        return client.request("GET", Orkosi.path("/runs/{id}", id), null, null);
    }
}
