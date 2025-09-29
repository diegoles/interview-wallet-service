/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.domain.port.out;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import com.diaz.edgar.service.wallet.movement.domain.dto.AccountEvent;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;

/**
 * @author Edgar Diaz
 */
public interface MovementRepositoryPort {

  /**
   * @param request
   * @return
   */
  MovementModel save(MovementModel request);

  /**
   * @return
   */
  List<MovementModel> findAll();

  /**
   * @param id
   * @return
   */
  Optional<MovementModel> findById(String id);

  /**
   * @param request
   * @return
   */
  MovementModel edit(MovementModel request);

  /**
   * @param id
   * @return
   */
  MovementModel deleteLogic(String id, MovementModel request);

  /**
   * @param number
   * @return
   */
  AccountEvent findAccountByNumber(String number);
  
  /**
   * @param numbers
   * @return
   */
  List<AccountEvent> findAccountByNumbers(List<String> numbers);

  /**
   * @param accountEvent
   */
  void notifyNewBalance(AccountEvent accountEvent);

  /**
   * @param startDate
   * @param endDate
   * @return
   */
  List<MovementModel> findByRangeDate(LocalDateTime startDate, LocalDateTime endDate);
}
