/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.exception;

/**
 * @author Edgar Diaz
 */
public class MovementNotFoundException extends RuntimeException {

  /**
   * 
   */
  private static final long serialVersionUID = 6814331174083413838L;

  public MovementNotFoundException(String message) {
    super(message);
  }

  public MovementNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }
}
