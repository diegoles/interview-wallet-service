/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Edgar Diaz
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovementReportModel implements Serializable {

  /**
   * 
   */
  private static final long serialVersionUID = -1121739598901672284L;

  private LocalDateTime date;
  private String clientName;
  private String accountNumber;
  private String accountType;
  private BigDecimal movementValue;
  private BigDecimal balance;
  private Boolean movementStatus;
  private BigDecimal accountBalance;

}
