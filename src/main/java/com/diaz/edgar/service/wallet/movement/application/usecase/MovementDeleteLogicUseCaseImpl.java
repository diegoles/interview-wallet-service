/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.wallet.movement.application.exception.MovementNotFoundException;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementDeleteLogicUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementDeleteLogicUseCaseImpl implements MovementDeleteLogicUseCase {

  private final MovementRepositoryPort movementRepositoryPort;

  @Override
  public MovementModel deleteLogic(String id) {
    Optional<MovementModel> byId = movementRepositoryPort.findById(id);
    if (byId.isEmpty()) {
      throw new MovementNotFoundException("Movement not found");
    }

    MovementModel clientModel = byId.get();
    clientModel.setStatus(Boolean.FALSE);
    return movementRepositoryPort.deleteLogic(id, clientModel);
  }

}
