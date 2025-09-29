/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.service;

import java.util.List;
import java.util.Optional;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementReportModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementFindAllUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementFindByIdUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementReportUseCase;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementSearchService
    implements MovementFindAllUseCase, MovementFindByIdUseCase, MovementReportUseCase {

  private final MovementFindAllUseCase movementFindAllUseCase;
  private final MovementFindByIdUseCase movementFindByIdUseCase;
  private final MovementReportUseCase movementReportUseCase;

  @Override
  public Optional<MovementModel> findById(String id) {
    return movementFindByIdUseCase.findById(id);
  }

  @Override
  public List<MovementModel> findAll() {
    return movementFindAllUseCase.findAll();
  }

  @Override
  public List<MovementReportModel> findMovementsReport(String rangeDate, String clientName) {
    return movementReportUseCase.findMovementsReport(rangeDate, clientName);
  }

}
