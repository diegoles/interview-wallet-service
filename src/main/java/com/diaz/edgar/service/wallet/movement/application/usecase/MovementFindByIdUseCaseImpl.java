/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.wallet.movement.application.exception.MovementNotFoundException;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementFindByIdUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementFindByIdUseCaseImpl implements MovementFindByIdUseCase {

  private final MovementRepositoryPort movementRepositoryPort;

  @Override
  public Optional<MovementModel> findById(String id) {
    Optional<MovementModel> findById = movementRepositoryPort.findById(id);
    if (findById.isEmpty()) {
      throw new MovementNotFoundException("Entity not found");
    }
    return findById;
  }

}
