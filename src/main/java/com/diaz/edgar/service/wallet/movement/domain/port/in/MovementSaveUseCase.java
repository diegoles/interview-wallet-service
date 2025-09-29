/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.port.in;

import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;

/**
 * @author Edgar Diaz
 */
public interface MovementSaveUseCase {

  /**
   * @param request
   * @return
   */
  MovementModel save(MovementModel request);
}
