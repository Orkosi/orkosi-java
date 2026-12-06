// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.resources.AccountResource;
import com.orkosi.resources.AdsResource;
import com.orkosi.resources.AgentsResource;
import com.orkosi.resources.BillingResource;
import com.orkosi.resources.BookingsResource;
import com.orkosi.resources.CompaniesResource;
import com.orkosi.resources.McpResource;
import com.orkosi.resources.MetaResource;
import com.orkosi.resources.ProductsResource;
import com.orkosi.resources.ProtocolsResource;
import com.orkosi.resources.RadarResource;
import com.orkosi.resources.RunsResource;
import com.orkosi.resources.SocialResource;
import com.orkosi.resources.TasksResource;
import com.orkosi.resources.TemplatesResource;
import com.orkosi.resources.ToolsResource;
import com.orkosi.resources.WorkspaceResource;
import java.util.Map;

/**
 * The areas of the Orkosi API, one accessor per area, each holding one method per route.
 *
 * <p>{@link Orkosi} is the client: it extends this class and sends the calls.
 */
public abstract class OrkosiApi {
    private final AccountResource account = new AccountResource(this);
    private final ProductsResource products = new ProductsResource(this);
    private final TasksResource tasks = new TasksResource(this);
    private final AgentsResource agents = new AgentsResource(this);
    private final TemplatesResource templates = new TemplatesResource(this);
    private final CompaniesResource companies = new CompaniesResource(this);
    private final ProtocolsResource protocols = new ProtocolsResource(this);
    private final RunsResource runs = new RunsResource(this);
    private final BillingResource billing = new BillingResource(this);
    private final WorkspaceResource workspace = new WorkspaceResource(this);
    private final ToolsResource tools = new ToolsResource(this);
    private final SocialResource social = new SocialResource(this);
    private final AdsResource ads = new AdsResource(this);
    private final RadarResource radar = new RadarResource(this);
    private final BookingsResource bookings = new BookingsResource(this);
    private final McpResource mcp = new McpResource(this);
    private final MetaResource meta = new MetaResource(this);

    /** Only {@link Orkosi} extends this class. */
    OrkosiApi() {}

    /**
     * One call to the API, sent with the API key.
     *
     * @param method GET, POST, PATCH, PUT or DELETE
     * @param path the route under /api/v1/public, for example /products
     * @param query the query parameters, or null for none
     * @param body the JSON to send, or null to send none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public abstract JsonNode request(String method, String path, Map<String, Object> query, Object body);

    /**
     * One call to the API, with or without the API key.
     *
     * @param method GET, POST, PATCH, PUT or DELETE
     * @param path the route under /api/v1/public, for example /products
     * @param query the query parameters, or null for none
     * @param body the JSON to send, or null to send none
     * @param auth false for the routes that need no key (signup, health, the API document)
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public abstract JsonNode request(
            String method, String path, Map<String, Object> query, Object body, boolean auth);

    /**
     * Sign up and identity.
     *
     * @return the <code>account</code> area of the API
     */
    public AccountResource account() {
        return account;
    }

    /**
     * The products (apps, sites, SaaS) of the workspace.
     *
     * @return the <code>products</code> area of the API
     */
    public ProductsResource products() {
        return products;
    }

    /**
     * Work orders on a product; Orkosi builds them.
     *
     * @return the <code>tasks</code> area of the API
     */
    public TasksResource tasks() {
        return tasks;
    }

    /**
     * The agents area of the API.
     *
     * @return the <code>agents</code> area of the API
     */
    public AgentsResource agents() {
        return agents;
    }

    /**
     * The templates area of the API.
     *
     * @return the <code>templates</code> area of the API
     */
    public TemplatesResource templates() {
        return templates;
    }

    /**
     * The companies area of the API.
     *
     * @return the <code>companies</code> area of the API
     */
    public CompaniesResource companies() {
        return companies;
    }

    /**
     * The protocols area of the API.
     *
     * @return the <code>protocols</code> area of the API
     */
    public ProtocolsResource protocols() {
        return protocols;
    }

    /**
     * The runs area of the API.
     *
     * @return the <code>runs</code> area of the API
     */
    public RunsResource runs() {
        return runs;
    }

    /**
     * The billing area of the API.
     *
     * @return the <code>billing</code> area of the API
     */
    public BillingResource billing() {
        return billing;
    }

    /**
     * The actions of the Orkosi assistant, for an assistant you bring.
     *
     * @return the <code>workspace</code> area of the API
     */
    public WorkspaceResource workspace() {
        return workspace;
    }

    /**
     * Free utilities that run without credits: SEO, text, data, developer, business.
     *
     * @return the <code>tools</code> area of the API
     */
    public ToolsResource tools() {
        return tools;
    }

    /**
     * Social publishing: write, schedule and publish posts on the connected accounts.
     *
     * @return the <code>social</code> area of the API
     */
    public SocialResource social() {
        return social;
    }

    /**
     * Ads: campaigns, ad sets, ads and creatives, put live on Meta.
     *
     * @return the <code>ads</code> area of the API
     */
    public AdsResource ads() {
        return ads;
    }

    /**
     * Brand radar: what is said about a business on the web, Reddit, X and elsewhere, which mentions are harmful, and
     * who is behind each website.
     *
     * @return the <code>radar</code> area of the API
     */
    public RadarResource radar() {
        return radar;
    }

    /**
     * The appointment book of a product: services, team, free times, appointments and clients.
     *
     * @return the <code>bookings</code> area of the API
     */
    public BookingsResource bookings() {
        return bookings;
    }

    /**
     * Model Context Protocol transport.
     *
     * @return the <code>mcp</code> area of the API
     */
    public McpResource mcp() {
        return mcp;
    }

    /**
     * The meta area of the API.
     *
     * @return the <code>meta</code> area of the API
     */
    public MetaResource meta() {
        return meta;
    }
}
