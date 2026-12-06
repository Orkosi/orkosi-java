// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The products (apps, sites, SaaS) of the workspace.
 *
 * <p>Reached through <code>orkosi.products()</code>.
 */
public final class ProductsResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.products()</code>.
     *
     * @param client the client that sends the calls
     */
    public ProductsResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * List products.
     *
     * <p><code>GET /products</code>
     *
     * <p>Query: limit, offset, status
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listProducts(Map<String, Object> query) {
        return client.request("GET", "/products", query, null);
    }

    /**
     * List products.
     *
     * <p><code>GET /products</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listProducts() {
        return listProducts(null);
    }

    /**
     * Create a product.
     *
     * <p><code>POST /products</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createProduct(Object body) {
        return client.request("POST", "/products", null, body);
    }

    /**
     * Get a product.
     *
     * <p><code>GET /products/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProduct(Object id) {
        return client.request("GET", Orkosi.path("/products/{id}", id), null, null);
    }

    /**
     * Rename, describe, pause, resume or archive a product.
     *
     * <p><code>PATCH /products/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateProduct(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/products/{id}", id), null, body);
    }

    /**
     * Archive a product (nothing is deleted).
     *
     * <p><code>DELETE /products/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode archiveProduct(Object id) {
        return client.request("DELETE", Orkosi.path("/products/{id}", id), null, null);
    }

    /**
     * Status of a product: hosting environments, latest builds/deploys and tasks.
     *
     * <p><code>GET /products/{id}/status</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProductStatus(Object id) {
        return client.request("GET", Orkosi.path("/products/{id}/status", id), null, null);
    }

    /**
     * Analytics of a product: visitors, visits, pageviews, bounce rate, visit duration and the chart.
     *
     * <p><code>GET /products/{id}/analytics</code>
     *
     * <p>Query: period, date, from, to, tz, interval, compare, filters
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProductAnalytics(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/products/{id}/analytics", id), query, null);
    }

    /**
     * Analytics of a product: visitors, visits, pageviews, bounce rate, visit duration and the chart.
     *
     * <p><code>GET /products/{id}/analytics</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProductAnalytics(Object id) {
        return getProductAnalytics(id, null);
    }

    /**
     * Analytics of a product grouped by one dimension (pages, sources, countries, devices, events&#8230;).
     *
     * <p><code>GET /products/{id}/analytics/breakdown</code>
     *
     * <p>Query: dimension, period, date, from, to, tz, interval, compare, filters, limit, offset, search
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProductAnalyticsBreakdown(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/products/{id}/analytics/breakdown", id), query, null);
    }

    /**
     * Analytics of a product grouped by one dimension (pages, sources, countries, devices, events&#8230;).
     *
     * <p><code>GET /products/{id}/analytics/breakdown</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProductAnalyticsBreakdown(Object id) {
        return getProductAnalyticsBreakdown(id, null);
    }

    /**
     * Revenue of a product by source: which channel the visitors, sign-ups, customers and revenue came from.
     *
     * <p><code>GET /products/{id}/revenue-sources</code>
     *
     * <p>Query: range, by, model
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProductRevenueSources(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/products/{id}/revenue-sources", id), query, null);
    }

    /**
     * Revenue of a product by source: which channel the visitors, sign-ups, customers and revenue came from.
     *
     * <p><code>GET /products/{id}/revenue-sources</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getProductRevenueSources(Object id) {
        return getProductRevenueSources(id, null);
    }
}
