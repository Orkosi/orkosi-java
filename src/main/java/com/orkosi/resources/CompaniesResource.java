// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The companies area of the API.
 *
 * <p>Reached through <code>orkosi.companies()</code>.
 */
public final class CompaniesResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.companies()</code>.
     *
     * @param client the client that sends the calls
     */
    public CompaniesResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * List companies.
     *
     * <p><code>GET /companies</code>
     *
     * <p>Query: limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listCompanies(Map<String, Object> query) {
        return client.request("GET", "/companies", query, null);
    }

    /**
     * List companies.
     *
     * <p><code>GET /companies</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listCompanies() {
        return listCompanies(null);
    }

    /**
     * Create a company.
     *
     * <p><code>POST /companies</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createCompany(Object body) {
        return client.request("POST", "/companies", null, body);
    }

    /**
     * Get a company.
     *
     * <p><code>GET /companies/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getCompany(Object id) {
        return client.request("GET", Orkosi.path("/companies/{id}", id), null, null);
    }

    /**
     * List members.
     *
     * <p><code>GET /companies/{id}/members</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listCompanyMembers(Object id) {
        return client.request("GET", Orkosi.path("/companies/{id}/members", id), null, null);
    }

    /**
     * Add a member.
     *
     * <p><code>POST /companies/{id}/members</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode addCompanyMember(Object id, Object body) {
        return client.request("POST", Orkosi.path("/companies/{id}/members", id), null, body);
    }

    /**
     * Remove a member.
     *
     * <p><code>DELETE /companies/{id}/members/{userId}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param userId the value of <code>{userId}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode removeCompanyMember(Object id, Object userId) {
        return client.request("DELETE", Orkosi.path("/companies/{id}/members/{userId}", id, userId), null, null);
    }
}
