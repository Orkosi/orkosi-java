package com.orkosi;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * A call to the API failed: the API answered with a status outside 2xx, or the call could not be sent.
 *
 * <p>It is unchecked, so a call needs no {@code throws} clause; catch it where you can act on it.
 */
public class OrkosiException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /** The HTTP status, 0 when no answer arrived. */
    private final int status;

    /** The stable machine code of the API, or null. */
    private final String code;

    /** The answer as the API sent it, or null. Every node Jackson creates is serializable, the type does not say so. */
    @SuppressWarnings("serial")
    private final JsonNode body;

    /** The X-Request-Id header of the answer, or null. */
    private final String requestId;

    /**
     * Creates the exception of a failed call.
     *
     * @param message what failed, for example {@code GET /products/9: 404 Product not found}
     * @param status the HTTP status, 0 when no answer arrived
     * @param code the stable machine code of the API, or null
     * @param body the answer as the API sent it, or null
     * @param requestId the X-Request-Id header of the answer, or null
     */
    public OrkosiException(String message, int status, String code, JsonNode body, String requestId) {
        this(message, status, code, body, requestId, null);
    }

    /**
     * Creates the exception of a failed call that has a cause.
     *
     * @param message what failed
     * @param status the HTTP status, 0 when no answer arrived
     * @param code the stable machine code of the API, or null
     * @param body the answer as the API sent it, or null
     * @param requestId the X-Request-Id header of the answer, or null
     * @param cause the failure underneath, or null
     */
    protected OrkosiException(
            String message, int status, String code, JsonNode body, String requestId, Throwable cause) {
        super(message, cause);
        this.status = status;
        this.code = code;
        this.body = body;
        this.requestId = requestId;
    }

    /**
     * The HTTP status of the answer.
     *
     * @return the status, 0 when no answer arrived
     */
    public int getStatus() {
        return status;
    }

    /**
     * The stable machine code of the API, for example {@code NOT_FOUND} or {@code VALIDATION_ERROR}.
     *
     * @return the code, or null when the answer carried none
     */
    public String getCode() {
        return code;
    }

    /**
     * The answer as the API sent it.
     *
     * @return the parsed JSON, a text node holding the raw text when the answer was not JSON, or null when it was
     *     empty
     */
    public JsonNode getBody() {
        return body;
    }

    /**
     * The X-Request-Id header of the answer, to quote when asking for support.
     *
     * @return the request id, or null when the answer carried none
     */
    public String getRequestId() {
        return requestId;
    }
}
