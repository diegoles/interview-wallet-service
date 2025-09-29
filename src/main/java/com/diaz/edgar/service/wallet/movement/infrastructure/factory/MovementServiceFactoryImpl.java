/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.factory;

import org.springframework.stereotype.Component;
import com.diaz.edgar.service.wallet.movement.application.factory.MovementServiceFactory;
import com.diaz.edgar.service.wallet.movement.application.service.MovementPersistService;
import com.diaz.edgar.service.wallet.movement.application.service.MovementSearchService;
import com.diaz.edgar.service.wallet.movement.application.usecase.MovementDeleteLogicUseCaseImpl;
import com.diaz.edgar.service.wallet.movement.application.usecase.MovementEditUseCaseImpl;
import com.diaz.edgar.service.wallet.movement.application.usecase.MovementFindAllUseCaseImpl;
import com.diaz.edgar.service.wallet.movement.application.usecase.MovementFindByIdUseCaseImpl;
import com.diaz.edgar.service.wallet.movement.application.usecase.MovementReportUseCaseImpl;
import com.diaz.edgar.service.wallet.movement.application.usecase.MovementSaveUseCaseImpl;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;

/**
 * @author Edgar Diaz
 */
@Component
public class MovementServiceFactoryImpl implements MovementServiceFactory {

  @Override
  public MovementPersistService movementPersistService(
      MovementRepositoryPort movementRepositoryPort) {
    return new MovementPersistService(new MovementSaveUseCaseImpl(movementRepositoryPort),
        new MovementEditUseCaseImpl(movementRepositoryPort),
        new MovementDeleteLogicUseCaseImpl(movementRepositoryPort));
  }

  @Override
  public MovementSearchService movementSearchService(
      MovementRepositoryPort movementRepositoryPort) {
    return new MovementSearchService(new MovementFindAllUseCaseImpl(movementRepositoryPort),
        new MovementFindByIdUseCaseImpl(movementRepositoryPort),
        new MovementReportUseCaseImpl(movementRepositoryPort));
  }

}
