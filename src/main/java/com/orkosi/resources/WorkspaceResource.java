// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;

/**
 * The actions of the Orkosi assistant, for an assistant you bring.
 *
 * <p>Reached through <code>orkosi.workspace()</code>.
 */
public final class WorkspaceResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.workspace()</code>.
     *
     * @param client the client that sends the calls
     */
    public WorkspaceResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * The actions of the Orkosi assistant this key can run.
     *
     * <p><code>GET /actions</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listActions() {
        return client.request("GET", "/actions", null, null);
    }

    /**
     * Run one action of the Orkosi assistant for the workspace.
     *
     * <p><code>POST /actions/{name}</code>
     *
     * @param name the value of <code>{name}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write, or null to send none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode runAction(Object name, Object body) {
        return client.request("POST", Orkosi.path("/actions/{name}", name), null, body);
    }

    /**
     * Run one action of the Orkosi assistant for the workspace.
     *
     * <p><code>POST /actions/{name}</code>
     *
     * @param name the value of <code>{name}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode runAction(Object name) {
        return runAction(name, null);
    }

    /**
     * Send the answer of the person to a proposed change.
     *
     * <p><code>POST /confirmations/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write, or null to send none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode decideConfirmation(Object id, Object body) {
        return client.request("POST", Orkosi.path("/confirmations/{id}", id), null, body);
    }

    /**
     * Send the answer of the person to a proposed change.
     *
     * <p><code>POST /confirmations/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode decideConfirmation(Object id) {
        return decideConfirmation(id, null);
    }
}
