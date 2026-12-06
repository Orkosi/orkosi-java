// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * Ads: campaigns, ad sets, ads and creatives, put live on Meta.
 *
 * <p>Reached through <code>orkosi.ads()</code>.
 */
public final class AdsResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.ads()</code>.
     *
     * @param client the client that sends the calls
     */
    public AdsResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * The ad accounts a campaign can run on.
     *
     * <p><code>GET /ads/accounts</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAdAccounts() {
        return client.request("GET", "/ads/accounts", null, null);
    }

    /**
     * The objectives a campaign can have.
     *
     * <p><code>GET /ads/objectives</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAdObjectives() {
        return client.request("GET", "/ads/objectives", null, null);
    }

    /**
     * Find interests or places to target.
     *
     * <p><code>GET /ads/targeting/search</code>
     *
     * <p>Query: q, type, country, limit
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode searchAdTargeting(Map<String, Object> query) {
        return client.request("GET", "/ads/targeting/search", query, null);
    }

    /**
     * Find interests or places to target.
     *
     * <p><code>GET /ads/targeting/search</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode searchAdTargeting() {
        return searchAdTargeting(null);
    }

    /**
     * The campaigns of the workspace, newest first.
     *
     * <p><code>GET /ads/campaigns</code>
     *
     * <p>Query: limit, offset, status, product, provider
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAdCampaigns(Map<String, Object> query) {
        return client.request("GET", "/ads/campaigns", query, null);
    }

    /**
     * The campaigns of the workspace, newest first.
     *
     * <p><code>GET /ads/campaigns</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAdCampaigns() {
        return listAdCampaigns(null);
    }

    /**
     * Create a campaign as a draft.
     *
     * <p><code>POST /ads/campaigns</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createAdCampaign(Object body) {
        return client.request("POST", "/ads/campaigns", null, body);
    }

    /**
     * One campaign with its ad sets and ads.
     *
     * <p><code>GET /ads/campaigns/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdCampaign(Object id) {
        return client.request("GET", Orkosi.path("/ads/campaigns/{id}", id), null, null);
    }

    /**
     * Change a campaign.
     *
     * <p><code>PATCH /ads/campaigns/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateAdCampaign(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/ads/campaigns/{id}", id), null, body);
    }

    /**
     * Remove a campaign.
     *
     * <p><code>DELETE /ads/campaigns/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode deleteAdCampaign(Object id) {
        return client.request("DELETE", Orkosi.path("/ads/campaigns/{id}", id), null, null);
    }

    /**
     * Put a campaign live on Meta: real spend starts.
     *
     * <p><code>POST /ads/campaigns/{id}/publish</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode publishAdCampaign(Object id, Object body) {
        return client.request("POST", Orkosi.path("/ads/campaigns/{id}/publish", id), null, body);
    }

    /**
     * Pause a live campaign: the spend stops.
     *
     * <p><code>POST /ads/campaigns/{id}/pause</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode pauseAdCampaign(Object id) {
        return client.request("POST", Orkosi.path("/ads/campaigns/{id}/pause", id), null, null);
    }

    /**
     * Resume a paused campaign: the spend starts again.
     *
     * <p><code>POST /ads/campaigns/{id}/resume</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode resumeAdCampaign(Object id, Object body) {
        return client.request("POST", Orkosi.path("/ads/campaigns/{id}/resume", id), null, body);
    }

    /**
     * Impressions, reach, clicks, conversions and spend of a campaign.
     *
     * <p><code>GET /ads/campaigns/{id}/metrics</code>
     *
     * <p>Query: from, to, granularity
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdCampaignMetrics(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/ads/campaigns/{id}/metrics", id), query, null);
    }

    /**
     * Impressions, reach, clicks, conversions and spend of a campaign.
     *
     * <p><code>GET /ads/campaigns/{id}/metrics</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdCampaignMetrics(Object id) {
        return getAdCampaignMetrics(id, null);
    }

    /**
     * The ad sets of a campaign.
     *
     * <p><code>GET /ads/campaigns/{id}/adsets</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAdSets(Object id) {
        return client.request("GET", Orkosi.path("/ads/campaigns/{id}/adsets", id), null, null);
    }

    /**
     * Add an ad set: an audience and its budget.
     *
     * <p><code>POST /ads/campaigns/{id}/adsets</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createAdSet(Object id, Object body) {
        return client.request("POST", Orkosi.path("/ads/campaigns/{id}/adsets", id), null, body);
    }

    /**
     * Change an ad set.
     *
     * <p><code>PATCH /ads/campaigns/{id}/adsets/{setId}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param setId the value of <code>{setId}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateAdSet(Object id, Object setId, Object body) {
        return client.request("PATCH", Orkosi.path("/ads/campaigns/{id}/adsets/{setId}", id, setId), null, body);
    }

    /**
     * Remove an ad set.
     *
     * <p><code>DELETE /ads/campaigns/{id}/adsets/{setId}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param setId the value of <code>{setId}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode deleteAdSet(Object id, Object setId) {
        return client.request("DELETE", Orkosi.path("/ads/campaigns/{id}/adsets/{setId}", id, setId), null, null);
    }

    /**
     * The ads of a campaign.
     *
     * <p><code>GET /ads/campaigns/{id}/ads</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAds(Object id) {
        return client.request("GET", Orkosi.path("/ads/campaigns/{id}/ads", id), null, null);
    }

    /**
     * Add an ad: a creative shown to an ad set.
     *
     * <p><code>POST /ads/campaigns/{id}/ads</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createAd(Object id, Object body) {
        return client.request("POST", Orkosi.path("/ads/campaigns/{id}/ads", id), null, body);
    }

    /**
     * Change an ad.
     *
     * <p><code>PATCH /ads/campaigns/{id}/ads/{adId}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param adId the value of <code>{adId}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateAd(Object id, Object adId, Object body) {
        return client.request("PATCH", Orkosi.path("/ads/campaigns/{id}/ads/{adId}", id, adId), null, body);
    }

    /**
     * Remove an ad.
     *
     * <p><code>DELETE /ads/campaigns/{id}/ads/{adId}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param adId the value of <code>{adId}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode deleteAd(Object id, Object adId) {
        return client.request("DELETE", Orkosi.path("/ads/campaigns/{id}/ads/{adId}", id, adId), null, null);
    }

    /**
     * The creatives of the workspace: the text and picture of an ad.
     *
     * <p><code>GET /ads/creatives</code>
     *
     * <p>Query: limit, offset, product, status
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAdCreatives(Map<String, Object> query) {
        return client.request("GET", "/ads/creatives", query, null);
    }

    /**
     * The creatives of the workspace: the text and picture of an ad.
     *
     * <p><code>GET /ads/creatives</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listAdCreatives() {
        return listAdCreatives(null);
    }

    /**
     * Add a creative from text and a picture or video you already have.
     *
     * <p><code>POST /ads/creatives</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createAdCreative(Object body) {
        return client.request("POST", "/ads/creatives", null, body);
    }

    /**
     * One creative.
     *
     * <p><code>GET /ads/creatives/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdCreative(Object id) {
        return client.request("GET", Orkosi.path("/ads/creatives/{id}", id), null, null);
    }

    /**
     * Change a creative.
     *
     * <p><code>PATCH /ads/creatives/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateAdCreative(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/ads/creatives/{id}", id), null, body);
    }

    /**
     * Remove a creative.
     *
     * <p><code>DELETE /ads/creatives/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode deleteAdCreative(Object id) {
        return client.request("DELETE", Orkosi.path("/ads/creatives/{id}", id), null, null);
    }

    /**
     * Every campaign added up: totals, the daily series and the campaigns.
     *
     * <p><code>GET /ads/metrics/overview</code>
     *
     * <p>Query: from, to, product
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdsOverview(Map<String, Object> query) {
        return client.request("GET", "/ads/metrics/overview", query, null);
    }

    /**
     * Every campaign added up: totals, the daily series and the campaigns.
     *
     * <p><code>GET /ads/metrics/overview</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdsOverview() {
        return getAdsOverview(null);
    }

    /**
     * Pacing per campaign: budget, spent, share of the cap, projected spend and alerts.
     *
     * <p><code>GET /ads/budget</code>
     *
     * <p>Query: from, to, product
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdsBudget(Map<String, Object> query) {
        return client.request("GET", "/ads/budget", query, null);
    }

    /**
     * Pacing per campaign: budget, spent, share of the cap, projected spend and alerts.
     *
     * <p><code>GET /ads/budget</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getAdsBudget() {
        return getAdsBudget(null);
    }
}
