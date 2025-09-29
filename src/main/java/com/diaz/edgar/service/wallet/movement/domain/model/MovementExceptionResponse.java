/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.model;

import java.time.LocalDateTime;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

/**
 * @author Edgar Diaz
 */
@AllArgsConstructor
@Getter
@Builder
public class MovementExceptionResponse {
  private LocalDateTime date;
  private String message;
  private String detail;
  private Map<String, String> details;
}
