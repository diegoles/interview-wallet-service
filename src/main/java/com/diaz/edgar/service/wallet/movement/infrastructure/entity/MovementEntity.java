/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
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
@Table(name = "movements")
public class MovementEntity implements Serializable {

  /**
   * 
   */
  private static final long serialVersionUID = -392003680278419413L;

  @Id
  private String id;
  private LocalDateTime date;
  private String type;
  @Column(name = "movement_value")
  private BigDecimal movementValue;
  private BigDecimal balance;
  @Column(name = "status")
  private Boolean status;
  private String movement;
  private String accountNumber;
}
