/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.exception;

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
import com.diaz.edgar.service.wallet.movement.application.exception.MovementNotFoundException;
import com.diaz.edgar.service.wallet.movement.application.exception.MovementValidationException;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementExceptionResponse;

/**
 * @author Edgar Diaz
 */
@RestControllerAdvice(basePackages = {"com.diaz.edgar.service.wallet.movement.infrastructure"})
public class MovementResponseExceptionHandler extends ResponseEntityExceptionHandler {


  @ExceptionHandler(Exception.class)
  public final ResponseEntity<MovementExceptionResponse> manageAllExceptions(Exception ex,
      WebRequest request) {

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(MovementExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).build());
  }

  @ExceptionHandler(MovementNotFoundException.class)
  public final ResponseEntity<MovementExceptionResponse> manageClientFoundException(
      MovementNotFoundException ex, WebRequest request) {

    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(MovementExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).build());
  }

  @ExceptionHandler(MovementValidationException.class)
  public ResponseEntity<MovementExceptionResponse> handleValidationException(
      MovementValidationException ex, WebRequest request) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(MovementExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).details(ex.getErrors()).build());
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
      HttpHeaders headers, HttpStatusCode status, WebRequest request) {
    return ResponseEntity.badRequest()
        .body(MovementExceptionResponse.builder().date(LocalDateTime.now()).message(ex.getMessage())
            .detail(request.getDescription(Boolean.FALSE)).build());
  }
}
