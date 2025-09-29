/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.exception;

import java.util.Map;
import lombok.Getter;

/**
 * @author Edgar Diaz
 */
public class AccountValidationException extends RuntimeException {

  /**
   * 
   */
  private static final long serialVersionUID = -27677481539514785L;

  @Getter
  private Map<String, String> errors;

  public AccountValidationException(Map<String, String> errors) {
    super("Validation errors occurred.");
    this.errors = errors;
  }

  public AccountValidationException(String message) {
    super(message);
  }

  public AccountValidationException(String message, Throwable cause) {
    super(message, cause);
  }
}
