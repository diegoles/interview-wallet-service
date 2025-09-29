/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.usecase;

import java.util.List;
import org.apache.commons.collections4.CollectionUtils;
import com.diaz.edgar.service.wallet.movement.application.exception.MovementNotFoundException;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementFindAllUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementFindAllUseCaseImpl implements MovementFindAllUseCase {

  private final MovementRepositoryPort movementRepositoryPort;

  @Override
  public List<MovementModel> findAll() {
    List<MovementModel> findAll = movementRepositoryPort.findAll();
    if (CollectionUtils.isEmpty(findAll)) {
      throw new MovementNotFoundException("Clients not found");
    }
    return findAll;
  }

}
