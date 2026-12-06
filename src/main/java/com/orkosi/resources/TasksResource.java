// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * Work orders on a product; Orkosi builds them.
 *
 * <p>Reached through <code>orkosi.tasks()</code>.
 */
public final class TasksResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.tasks()</code>.
     *
     * @param client the client that sends the calls
     */
    public TasksResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * List tasks.
     *
     * <p><code>GET /tasks</code>
     *
     * <p>Query: limit, offset, status, priority, product_id, assignee
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listTasks(Map<String, Object> query) {
        return client.request("GET", "/tasks", query, null);
    }

    /**
     * List tasks.
     *
     * <p><code>GET /tasks</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listTasks() {
        return listTasks(null);
    }

    /**
     * Create a task on a product.
     *
     * <p><code>POST /tasks</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createTask(Object body) {
        return client.request("POST", "/tasks", null, body);
    }

    /**
     * Get a task.
     *
     * <p><code>GET /tasks/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getTask(Object id) {
        return client.request("GET", Orkosi.path("/tasks/{id}", id), null, null);
    }

    /**
     * Update a task.
     *
     * <p><code>PATCH /tasks/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateTask(Object id, Object body) {
        return client.request("PATCH", Orkosi.path("/tasks/{id}", id), null, body);
    }

    /**
     * Cancel a task (status cancelled).
     *
     * <p><code>DELETE /tasks/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode cancelTask(Object id) {
        return client.request("DELETE", Orkosi.path("/tasks/{id}", id), null, null);
    }

    /**
     * Approve, reject or answer a task that waits for the person.
     *
     * <p><code>POST /tasks/{id}/decide</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode decideTask(Object id, Object body) {
        return client.request("POST", Orkosi.path("/tasks/{id}/decide", id), null, body);
    }

    /**
     * The task report as Markdown.
     *
     * <p><code>GET /tasks/{id}/report</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getTaskReport(Object id) {
        return client.request("GET", Orkosi.path("/tasks/{id}/report", id), null, null);
    }
}
