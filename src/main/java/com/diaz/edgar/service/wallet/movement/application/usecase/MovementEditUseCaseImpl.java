/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.wallet.movement.application.exception.MovementNotFoundException;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementEditUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementEditUseCaseImpl implements MovementEditUseCase {

  private final MovementRepositoryPort movementRepositoryPort;

  @Override
  public MovementModel edit(String id, MovementModel request) {
    Optional<MovementModel> byId = movementRepositoryPort.findById(id);
    if (byId.isEmpty()) {
      throw new MovementNotFoundException("Movement not found");
    }

    MovementModel movementModel = byId.get();
    movementModel.setBalance(request.getBalance());
    movementModel.setDate(request.getDate());
    movementModel.setMovement(request.getMovement());
    movementModel.setStatus(request.getStatus());
    movementModel.setType(request.getType());
    movementModel.setMovementValue(request.getMovementValue());

    return movementRepositoryPort.edit(movementModel);
  }

}
