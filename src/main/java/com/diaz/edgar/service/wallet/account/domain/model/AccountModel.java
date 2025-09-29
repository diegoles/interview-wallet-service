/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;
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
public class AccountModel implements Serializable {

  /**
   * 
   */
  private static final long serialVersionUID = -6820853501582019679L;

  private String id;
  private String number;
  private String type;
  private BigDecimal balance;
  private Boolean status;
  private String clientName;
}
