/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.port.in;

import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;

/**
 * @author Edgar Diaz
 */
public interface MovementEditUseCase {
  /**
   * @param request
   * @return
   */
  MovementModel edit(String id, MovementModel request);
}
