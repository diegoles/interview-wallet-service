/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.port.in;

import java.util.List;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementReportModel;

/**
 * @author Edgar Diaz
 */
public interface MovementReportUseCase {

  /**
   * @param rangeDate
   * @param clientName
   * @return
   */
  List<MovementReportModel> findMovementsReport(String rangeDate, String clientName);
}
