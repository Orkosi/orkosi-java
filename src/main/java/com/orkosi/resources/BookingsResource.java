// Generated from the Orkosi public API by scripts/public-sdk in the Orkosi platform repository. Do not edit.

package com.orkosi.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import com.orkosi.OrkosiApi;
import java.util.Map;

/**
 * The appointment book of a product: services, team, free times, appointments and clients.
 *
 * <p>Reached through <code>orkosi.bookings()</code>.
 */
public final class BookingsResource {
    private final OrkosiApi client;

    /**
     * Creates the area on a client. The client does this itself: use <code>orkosi.bookings()</code>.
     *
     * @param client the client that sends the calls
     */
    public BookingsResource(OrkosiApi client) {
        this.client = client;
    }

    /**
     * The services that can be booked.
     *
     * <p><code>GET /bookings/services</code>
     *
     * <p>Query: product_id
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingServices(Map<String, Object> query) {
        return client.request("GET", "/bookings/services", query, null);
    }

    /**
     * The services that can be booked.
     *
     * <p><code>GET /bookings/services</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingServices() {
        return listBookingServices(null);
    }

    /**
     * The team members that can be given an appointment.
     *
     * <p><code>GET /bookings/staff</code>
     *
     * <p>Query: product_id
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingStaff(Map<String, Object> query) {
        return client.request("GET", "/bookings/staff", query, null);
    }

    /**
     * The team members that can be given an appointment.
     *
     * <p><code>GET /bookings/staff</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingStaff() {
        return listBookingStaff(null);
    }

    /**
     * The free times of a service, day by day.
     *
     * <p><code>GET /bookings/availability</code>
     *
     * <p>Query: product_id, service_id, staff_id, from, days
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBookingAvailability(Map<String, Object> query) {
        return client.request("GET", "/bookings/availability", query, null);
    }

    /**
     * The free times of a service, day by day.
     *
     * <p><code>GET /bookings/availability</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBookingAvailability() {
        return getBookingAvailability(null);
    }

    /**
     * The appointments, by start time.
     *
     * <p><code>GET /bookings/appointments</code>
     *
     * <p>Query: product_id, from, to, status, staff_id, include_cancelled, limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingAppointments(Map<String, Object> query) {
        return client.request("GET", "/bookings/appointments", query, null);
    }

    /**
     * The appointments, by start time.
     *
     * <p><code>GET /bookings/appointments</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingAppointments() {
        return listBookingAppointments(null);
    }

    /**
     * Book a client into a free time.
     *
     * <p><code>POST /bookings/appointments</code>
     *
     * <p>Query: product_id
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createBookingAppointment(Object body, Map<String, Object> query) {
        return client.request("POST", "/bookings/appointments", query, body);
    }

    /**
     * Book a client into a free time.
     *
     * <p><code>POST /bookings/appointments</code>
     *
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode createBookingAppointment(Object body) {
        return createBookingAppointment(body, null);
    }

    /**
     * One appointment, by its id or its reference code.
     *
     * <p><code>GET /bookings/appointments/{id}</code>
     *
     * <p>Query: product_id
     *
     * @param id the value of <code>{id}</code> in the route
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBookingAppointment(Object id, Map<String, Object> query) {
        return client.request("GET", Orkosi.path("/bookings/appointments/{id}", id), query, null);
    }

    /**
     * One appointment, by its id or its reference code.
     *
     * <p><code>GET /bookings/appointments/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode getBookingAppointment(Object id) {
        return getBookingAppointment(id, null);
    }

    /**
     * Move an appointment, hand it to someone else, mark it or edit its note.
     *
     * <p><code>PATCH /bookings/appointments/{id}</code>
     *
     * <p>Query: product_id
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateBookingAppointment(Object id, Object body, Map<String, Object> query) {
        return client.request("PATCH", Orkosi.path("/bookings/appointments/{id}", id), query, body);
    }

    /**
     * Move an appointment, hand it to someone else, mark it or edit its note.
     *
     * <p><code>PATCH /bookings/appointments/{id}</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode updateBookingAppointment(Object id, Object body) {
        return updateBookingAppointment(id, body, null);
    }

    /**
     * Cancel an appointment.
     *
     * <p><code>POST /bookings/appointments/{id}/cancel</code>
     *
     * <p>Query: product_id
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode cancelBookingAppointment(Object id, Object body, Map<String, Object> query) {
        return client.request("POST", Orkosi.path("/bookings/appointments/{id}/cancel", id), query, body);
    }

    /**
     * Cancel an appointment.
     *
     * <p><code>POST /bookings/appointments/{id}/cancel</code>
     *
     * @param id the value of <code>{id}</code> in the route
     * @param body the JSON to send: a Map, a JsonNode or any object Jackson can write
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode cancelBookingAppointment(Object id, Object body) {
        return cancelBookingAppointment(id, body, null);
    }

    /**
     * The clients of the business, by name.
     *
     * <p><code>GET /bookings/clients</code>
     *
     * <p>Query: product_id, q, limit, offset
     *
     * @param query the query parameters, or null for none
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingClients(Map<String, Object> query) {
        return client.request("GET", "/bookings/clients", query, null);
    }

    /**
     * The clients of the business, by name.
     *
     * <p><code>GET /bookings/clients</code>
     *
     * @return the parsed JSON answer, or null when the answer is empty
     * @throws com.orkosi.OrkosiException when the API answers outside 2xx, or does not answer
     */
    public JsonNode listBookingClients() {
        return listBookingClients(null);
    }
}
