/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.factory;

import com.diaz.edgar.service.wallet.movement.application.service.MovementPersistService;
import com.diaz.edgar.service.wallet.movement.application.service.MovementSearchService;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;

/**
 * @author Edgar Diaz
 */
public interface MovementServiceFactory {

  /**
   * @param movementRepositoryPort
   * @return
   */
  MovementPersistService movementPersistService(MovementRepositoryPort movementRepositoryPort);


  /**
   * @param movementRepositoryPort
   * @return
   */
  MovementSearchService movementSearchService(MovementRepositoryPort movementRepositoryPort);

}
