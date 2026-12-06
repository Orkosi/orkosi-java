// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * Free utilities that run without credits: SEO, text, data, developer, business.
 *
 * <p>Reached through <code>orkosi.tools()</code>.
 */
public final class ToolsResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.tools()</code>.
     *
     * @param client the client that sends the calls
     */
    public ToolsResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * The free tools an agent can run, with their input schema.
     *
     * <p><code>GET /tools</code>
     *
     * <p>Query: lang
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listFreeTools(Map<String, Object> query) {
        return client.request("GET", "/tools", query, null, false);
    }

    /**
     * The free tools an agent can run, with their input schema.
     *
     * <p><code>GET /tools</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listFreeTools() {
        return listFreeTools(null);
    }

    /**
     * Run one free tool.
     *
     * <p><code>POST /tools/{slug}/run</code>
     *
     * <p>Query: lang
     *
     * @param slug the value of <code>{slug}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode runFreeTool(Object slug, Object body, Map<String, Object> query) {
        return client.request("POST", Orkosi.path("/tools/{slug}/run", slug), query, body);
    }

    /**
     * Run one free tool.
     *
     * <p><code>POST /tools/{slug}/run</code>
     *
     * @param slug the value of <code>{slug}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode runFreeTool(Object slug, Object body) {
        return runFreeTool(slug, body, null);
    }
}
