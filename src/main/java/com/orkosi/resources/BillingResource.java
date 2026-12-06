// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The billing area of the API.
 *
 * <p>Reached through <code>orkosi.billing()</code>.
 */
public final class BillingResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.billing()</code>.
     *
     * @param client the client that sends the calls
     */
    public BillingResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * Spend summary of the workspace.
     *
     * <p><code>GET /costs</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode costs() {
        return client.request("GET", "/costs", null, null);
    }

    /**
     * Credit balance of the workspace.
     *
     * <p><code>GET /credits</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getCredits() {
        return client.request("GET", "/credits", null, null);
    }

    /**
     * Credit charges of the last days, per task.
     *
     * <p><code>GET /credits/ledger</code>
     *
     * <p>Query: days, limit
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getCreditsLedger(Map<String, Object> query) {
        return client.request("GET", "/credits/ledger", query, null);
    }

    /**
     * Credit charges of the last days, per task.
     *
     * <p><code>GET /credits/ledger</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getCreditsLedger() {
        return getCreditsLedger(null);
    }

    /**
     * A payment link for the person: the plan, or a credit pack.
     *
     * <p><code>POST /billing/payment-link</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write, or null to send none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createPaymentLink(Object body) {
        return client.request("POST", "/billing/payment-link", null, body);
    }

    /**
     * A payment link for the person: the plan, or a credit pack.
     *
     * <p><code>POST /billing/payment-link</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createPaymentLink() {
        return createPaymentLink(null);
    }
}
