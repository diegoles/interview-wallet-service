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
public class MovementModel implements Serializable {

  /**
   * 
   */
  private static final long serialVersionUID = -6820853501582019679L;

  private String id;
  private LocalDateTime date;
  private String type;
  private BigDecimal movementValue;
  private BigDecimal balance;
  private Boolean status;
  private String movement;
  private String accountNumber;
}
