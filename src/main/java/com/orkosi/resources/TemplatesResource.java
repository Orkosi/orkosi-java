// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The templates area of the API.
 *
 * <p>Reached through <code>orkosi.templates()</code>.
 */
public final class TemplatesResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.templates()</code>.
     *
     * @param client the client that sends the calls
     */
    public TemplatesResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * List templates.
     *
     * <p><code>GET /templates</code>
     *
     * <p>Query: limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listTemplates(Map<String, Object> query) {
        return client.request("GET", "/templates", query, null);
    }

    /**
     * List templates.
     *
     * <p><code>GET /templates</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listTemplates() {
        return listTemplates(null);
    }

    /**
     * Create a template.
     *
     * <p><code>POST /templates</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createTemplate(Object body) {
        return client.request("POST", "/templates", null, body);
    }

    /**
     * Get a template.
     *
     * <p><code>GET /templates/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getTemplate(Object id) {
        return client.request("GET", Orkosi.path("/templates/{id}", id), null, null);
    }

    /**
     * Update a template.
     *
     * <p><code>PATCH /templates/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateTemplate(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/templates/{id}", id), null, body);
    }

    /**
     * Archive a template.
     *
     * <p><code>DELETE /templates/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode deleteTemplate(Object id) {
        return client.request("DELETE", Orkosi.path("/templates/{id}", id), null, null);
    }
}
