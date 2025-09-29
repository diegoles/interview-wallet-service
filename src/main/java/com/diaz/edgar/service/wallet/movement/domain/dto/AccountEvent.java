/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Edgar Diaz
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountEvent {
  private String id;
  private String number;
  private String type;
  private BigDecimal balance;
  private Boolean status;
  private String clientName;

}
