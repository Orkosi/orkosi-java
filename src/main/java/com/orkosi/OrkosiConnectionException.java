package com.orkosi;

/**
 * No answer arrived: the network failed or the call ran past its timeout. The status is 0 and the code is
 * {@code CONNECTION_ERROR}; {@link #getCause()} holds the failure underneath.
 */
public class OrkosiConnectionException extends OrkosiException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception of a call that got no answer.
     *
     * @param message what failed, for example {@code GET /products: no answer within 60000 ms}
     * @param cause the failure underneath, or null
     */
    public OrkosiConnectionException(String message, Throwable cause) {
        super(message, 0, "CONNECTION_ERROR", null, null, cause);
    }
}
