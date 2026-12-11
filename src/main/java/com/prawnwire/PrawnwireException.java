package com.prawnwire;

/**
 * The one exception every failed call throws.
 *
 * <p>It is unchecked. It never holds the API key.
 *
 * <ul>
 *   <li>{@link #getStatus()} is the HTTP status, or {@code 0} when no HTTP response arrived or the request was
 *       never sent.
 *   <li>{@link #getCode()} is the API's code as text: {@code "not_found"} or {@code "daily_cap"} for the agent
 *       style, {@code "400"} or {@code "701"} for the email style (and then {@link #getNumericCode()} is the
 *       number), or one of the SDK's own: {@code missing_api_key}, {@code network_error}, {@code timeout},
 *       {@code invalid_response}, {@code http_error}.
 *   <li>{@link #getRetryAfter()} is the seconds from a {@code Retry-After} header on an HTTP 429.
 * </ul>
 *
 * <p>The SDK never retries a request by itself, so a caller that retries a send after a timeout may send the
 * mail twice.
 */
public class PrawnwireException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  private final int status;
  private final String code;
  private final Integer numericCode;
  private final Integer retryAfter;

  /**
   * Creates an exception with a string code and no retry hint.
   *
   * @param status the HTTP status, or 0 when there was no response
   * @param code the error code
   * @param message the message
   */
  public PrawnwireException(int status, String code, String message) {
    this(status, code, null, message, null, null);
  }

  PrawnwireException(
      int status, String code, Integer numericCode, String message, Integer retryAfter, Throwable cause) {
    super(message, cause);
    this.status = status;
    this.code = code;
    this.numericCode = numericCode;
    this.retryAfter = retryAfter;
  }

  /**
   * The HTTP status.
   *
   * @return the HTTP status, or 0 when no HTTP response was received or the request was never sent
   */
  public int getStatus() {
    return status;
  }

  /**
   * The error code as text.
   *
   * @return the API's code or one of the SDK's own codes; an email style numeric code is returned as its digits
   */
  public String getCode() {
    return code;
  }

  /**
   * The error code when the API sent a number (the email style {@code ErrorCode}, such as 400 or 701).
   *
   * @return the number, or {@code null} when the code is a string
   */
  public Integer getNumericCode() {
    return numericCode;
  }

  /**
   * How long the API asked the caller to wait.
   *
   * @return whole seconds from the {@code Retry-After} header of an HTTP 429, or {@code null}
   */
  public Integer getRetryAfter() {
    return retryAfter;
  }
}
