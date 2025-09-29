/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.exception;

/**
 * @author Edgar Diaz
 */
public class AccountNotFoundException extends RuntimeException {

  /**
   * 
   */
  private static final long serialVersionUID = 6814331174083413838L;

  public AccountNotFoundException(String message) {
    super(message);
  }

  public AccountNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }
}
