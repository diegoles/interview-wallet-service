/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.service;

import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementDeleteLogicUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementEditUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementSaveUseCase;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementPersistService
    implements MovementSaveUseCase, MovementEditUseCase, MovementDeleteLogicUseCase {

  private final MovementSaveUseCase movementSaveUseCase;
  private final MovementEditUseCase movementEditUseCase;
  private final MovementDeleteLogicUseCase movementDeleteLogicUseCase;

  @Override
  public MovementModel deleteLogic(String id) {
    return movementDeleteLogicUseCase.deleteLogic(id);
  }

  @Override
  public MovementModel edit(String id, MovementModel request) {
    return movementEditUseCase.edit(id, request);
  }

  @Override
  public MovementModel save(MovementModel request) {
    return movementSaveUseCase.save(request);
  }

}
