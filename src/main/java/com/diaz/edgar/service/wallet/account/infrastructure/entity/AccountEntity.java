/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Edgar Diaz
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "accounts")
public class AccountEntity implements Serializable {

  /**
   * 
   */
  private static final long serialVersionUID = -392003680278419413L;

  @Id
  private String id;

  @Column(nullable = false, unique = true)
  private String number;
  private String type;
  private BigDecimal balance;
  private Boolean status;
  private String clientName;
}
