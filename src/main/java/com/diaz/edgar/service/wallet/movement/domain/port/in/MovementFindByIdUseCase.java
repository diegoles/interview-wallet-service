/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.port.in;

import java.util.Optional;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;

/**
 * @author Edgar Diaz
 */
public interface MovementFindByIdUseCase {
  /**
   * @param id
   * @return
   */
  Optional<MovementModel> findById(String id);
}
