// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * Social publishing: write, schedule and publish posts on the connected accounts.
 *
 * <p>Reached through <code>orkosi.social()</code>.
 */
public final class SocialResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.social()</code>.
     *
     * @param client the client that sends the calls
     */
    public SocialResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * The social accounts connected to the workspace.
     *
     * <p><code>GET /social/accounts</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listSocialAccounts() {
        return client.request("GET", "/social/accounts", null, null);
    }

    /**
     * Every network a post can go to and what a post may contain on it.
     *
     * <p><code>GET /social/platforms</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listSocialPlatforms() {
        return client.request("GET", "/social/platforms", null, null);
    }

    /**
     * Which networks take a first comment or a thread, and the limits of a thread part.
     *
     * <p><code>GET /social/capabilities</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getSocialCapabilities() {
        return client.request("GET", "/social/capabilities", null, null);
    }

    /**
     * The posts of the workspace, newest first.
     *
     * <p><code>GET /social/posts</code>
     *
     * <p>Query: limit, offset, status, product, from, to
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listSocialPosts(Map<String, Object> query) {
        return client.request("GET", "/social/posts", query, null);
    }

    /**
     * The posts of the workspace, newest first.
     *
     * <p><code>GET /social/posts</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listSocialPosts() {
        return listSocialPosts(null);
    }

    /**
     * Create a post: a draft, a scheduled post, or published now.
     *
     * <p><code>POST /social/posts</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createSocialPost(Object body) {
        return client.request("POST", "/social/posts", null, body);
    }

    /**
     * One post with its outcome on each network.
     *
     * <p><code>GET /social/posts/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getSocialPost(Object id) {
        return client.request("GET", Orkosi.path("/social/posts/{id}", id), null, null);
    }

    /**
     * Edit or (re)schedule a draft, scheduled or failed post.
     *
     * <p><code>PATCH /social/posts/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateSocialPost(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/social/posts/{id}", id), null, body);
    }

    /**
     * Remove a post from the workspace.
     *
     * <p><code>DELETE /social/posts/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode deleteSocialPost(Object id) {
        return client.request("DELETE", Orkosi.path("/social/posts/{id}", id), null, null);
    }

    /**
     * Publish a post now.
     *
     * <p><code>POST /social/posts/{id}/publish</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode publishSocialPost(Object id) {
        return client.request("POST", Orkosi.path("/social/posts/{id}/publish", id), null, null);
    }

    /**
     * Cancel a draft, scheduled or failed post.
     *
     * <p><code>POST /social/posts/{id}/cancel</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode cancelSocialPost(Object id) {
        return client.request("POST", Orkosi.path("/social/posts/{id}/cancel", id), null, null);
    }

    /**
     * What the networks report for a published post.
     *
     * <p><code>GET /social/posts/{id}/metrics</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getSocialPostMetrics(Object id) {
        return client.request("GET", Orkosi.path("/social/posts/{id}/metrics", id), null, null);
    }

    /**
     * Followers and reach per account, and the posts that did best.
     *
     * <p><code>GET /social/analytics</code>
     *
     * <p>Query: from, to, account_id
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getSocialAnalytics(Map<String, Object> query) {
        return client.request("GET", "/social/analytics", query, null);
    }

    /**
     * Followers and reach per account, and the posts that did best.
     *
     * <p><code>GET /social/analytics</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getSocialAnalytics() {
        return getSocialAnalytics(null);
    }

    /**
     * A link the person opens to connect a social account, an ad account or an app.
     *
     * <p><code>POST /connect/handover</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createConnectHandover(Object body) {
        return client.request("POST", "/connect/handover", null, body);
    }

    /**
     * The newest connect links of the workspace.
     *
     * <p><code>GET /connect/links</code>
     *
     * <p>Query: limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listConnectLinks(Map<String, Object> query) {
        return client.request("GET", "/connect/links", query, null);
    }

    /**
     * The newest connect links of the workspace.
     *
     * <p><code>GET /connect/links</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listConnectLinks() {
        return listConnectLinks(null);
    }

    /**
     * Make a single-use link where one of your users connects a social account.
     *
     * <p><code>POST /connect/links</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createConnectLink(Object body) {
        return client.request("POST", "/connect/links", null, body);
    }

    /**
     * One connect link: its state, and the connected account once it completed.
     *
     * <p><code>GET /connect/links/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getConnectLink(Object id) {
        return client.request("GET", Orkosi.path("/connect/links/{id}", id), null, null);
    }

    /**
     * Revoke a connect link that has not finished.
     *
     * <p><code>DELETE /connect/links/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode revokeConnectLink(Object id) {
        return client.request("DELETE", Orkosi.path("/connect/links/{id}", id), null, null);
    }
}
