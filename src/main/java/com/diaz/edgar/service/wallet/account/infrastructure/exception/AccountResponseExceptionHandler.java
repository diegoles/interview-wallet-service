/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.exception;

import java.time.LocalDateTime;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import com.diaz.edgar.service.wallet.account.application.exception.AccountNotFoundException;
import com.diaz.edgar.service.wallet.account.application.exception.AccountValidationException;
import com.diaz.edgar.service.wallet.account.domain.model.AccountExceptionResponse;

/**
 * @author Edgar Diaz
 */
@RestControllerAdvice(basePackages = {"com.diaz.edgar.service.wallet.account.infrastructure"})
public class AccountResponseExceptionHandler extends ResponseEntityExceptionHandler {


  @ExceptionHandler(Exception.class)
  public final ResponseEntity<AccountExceptionResponse> manageAllExceptions(Exception ex,
      WebRequest request) {

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(AccountExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).build());
  }

  @ExceptionHandler(AccountNotFoundException.class)
  public final ResponseEntity<AccountExceptionResponse> manageClientFoundException(
      AccountNotFoundException ex, WebRequest request) {

    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(AccountExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).build());
  }

  @ExceptionHandler(AccountValidationException.class)
  public ResponseEntity<AccountExceptionResponse> handleValidationException(
      AccountValidationException ex, WebRequest request) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(AccountExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).details(ex.getErrors()).build());
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
      HttpHeaders headers, HttpStatusCode status, WebRequest request) {
    return ResponseEntity.badRequest()
        .body(AccountExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).build());
  }
}
