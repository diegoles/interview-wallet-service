/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.exception;

import java.util.Map;
import lombok.Getter;

/**
 * @author Edgar Diaz
 */
public class MovementValidationException extends RuntimeException {

  /**
   * 
   */
  private static final long serialVersionUID = -27677481539514785L;

  @Getter
  private Map<String, String> errors;

  public MovementValidationException(Map<String, String> errors) {
    super("Validation errors occurred.");
    this.errors = errors;
  }

  public MovementValidationException(String message) {
    super(message);
  }

  public MovementValidationException(String message, Throwable cause) {
    super(message, cause);
  }
}
