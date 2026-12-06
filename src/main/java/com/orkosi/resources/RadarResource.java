// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * Brand radar: what is said about a business on the web, Reddit, X and elsewhere, which mentions are harmful, and who
 * is behind each website.
 *
 * <p>Reached through <code>orkosi.radar()</code>.
 */
public final class RadarResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.radar()</code>.
     *
     * @param client the client that sends the calls
     */
    public RadarResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * The brand radar of one product.
     *
     * <p><code>GET /radar</code>
     *
     * <p>Query: product_slug
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBrandRadar(Map<String, Object> query) {
        return client.request("GET", "/radar", query, null);
    }

    /**
     * The brand radar of one product.
     *
     * <p><code>GET /radar</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBrandRadar() {
        return getBrandRadar(null);
    }

    /**
     * Set the brand radar up for a product, or change what it watches.
     *
     * <p><code>PUT /radar/monitor</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode saveBrandRadarMonitor(Object body) {
        return client.request("PUT", "/radar/monitor", null, body);
    }

    /**
     * Every monitor of the workspace.
     *
     * <p><code>GET /radar/monitors</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBrandRadarMonitors() {
        return client.request("GET", "/radar/monitors", null, null);
    }

    /**
     * One monitor: figures, last scans, the watched website.
     *
     * <p><code>GET /radar/monitors/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBrandRadarMonitor(Object id) {
        return client.request("GET", Orkosi.path("/radar/monitors/{id}", id), null, null);
    }

    /**
     * The last scans of a monitor.
     *
     * <p><code>GET /radar/monitors/{id}/scans</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBrandRadarScans(Object id) {
        return client.request("GET", Orkosi.path("/radar/monitors/{id}/scans", id), null, null);
    }

    /**
     * Start a scan now.
     *
     * <p><code>POST /radar/monitors/{id}/scans</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode startBrandRadarScan(Object id) {
        return client.request("POST", Orkosi.path("/radar/monitors/{id}/scans", id), null, null);
    }

    /**
     * The mentions a monitor holds.
     *
     * <p><code>GET /radar/monitors/{id}/mentions</code>
     *
     * <p>Query: source, sentiment, harmful, status, q, limit, offset
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBrandRadarMentions(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/radar/monitors/{id}/mentions", id), query, null);
    }

    /**
     * The mentions a monitor holds.
     *
     * <p><code>GET /radar/monitors/{id}/mentions</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBrandRadarMentions(Object id) {
        return listBrandRadarMentions(id, null);
    }

    /**
     * What the watched website shows to the outside.
     *
     * <p><code>GET /radar/monitors/{id}/site</code>
     *
     * <p>Query: fresh
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBrandRadarOwnSite(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/radar/monitors/{id}/site", id), query, null);
    }

    /**
     * What the watched website shows to the outside.
     *
     * <p><code>GET /radar/monitors/{id}/site</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBrandRadarOwnSite(Object id) {
        return getBrandRadarOwnSite(id, null);
    }

    /**
     * One mention with what is known about its website.
     *
     * <p><code>GET /radar/mentions/{id}</code>
     *
     * <p>Query: fresh
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBrandRadarMention(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/radar/mentions/{id}", id), query, null);
    }

    /**
     * One mention with what is known about its website.
     *
     * <p><code>GET /radar/mentions/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBrandRadarMention(Object id) {
        return getBrandRadarMention(id, null);
    }

    /**
     * Mark a mention reviewed, dismissed or new again.
     *
     * <p><code>PATCH /radar/mentions/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateBrandRadarMention(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/radar/mentions/{id}", id), null, body);
    }

    /**
     * Hand a mention to the product&#8217;s agents as a task.
     *
     * <p><code>POST /radar/mentions/{id}/task</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createBrandRadarMentionTask(Object id) {
        return client.request("POST", Orkosi.path("/radar/mentions/{id}/task", id), null, null);
    }
}
