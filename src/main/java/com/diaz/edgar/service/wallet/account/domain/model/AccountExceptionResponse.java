/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.model;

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
public class AccountExceptionResponse {
  private LocalDateTime date;
  private String message;
  private String detail;
  private Map<String, String> details;
}
