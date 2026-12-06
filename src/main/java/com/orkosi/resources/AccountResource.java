// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.OrkosiApi;

/**
 * Sign up and identity.
 *
 * <p>Reached through <code>orkosi.account()</code>.
 */
public final class AccountResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.account()</code>.
     *
     * @param client the client that sends the calls
     */
    public AccountResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * Create an account and get an API key.
     *
     * <p><code>POST /signup</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode signup(Object body) {
        return client.request("POST", "/signup", null, body, false);
    }

    /**
     * Who am I: workspace, plan, scopes and credit balance.
     *
     * <p><code>GET /me</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode me() {
        return client.request("GET", "/me", null, null);
    }
}
