/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.port.in;

import java.util.List;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;

/**
 * @author Edgar Diaz
 */
public interface MovementFindAllUseCase {

  /**
   * @return
   */
  List<MovementModel> findAll();
}
