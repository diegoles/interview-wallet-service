/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.port.out;

import java.util.List;
import java.util.Optional;
import com.diaz.edgar.service.wallet.account.domain.dto.AccountEvent;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;

/**
 * @author Edgar Diaz
 */
public interface AccountRepositoryPort {

  /**
   * @param request
   * @return
   */
  AccountModel save(AccountModel request);

  /**
   * @return
   */
  List<AccountModel> findAll();

  /**
   * @param id
   * @return
   */
  Optional<AccountModel> findById(String id);

  /**
   * @param request
   * @return
   */
  AccountModel edit(AccountModel request);

  /**
   * @param id
   * @return
   */
  AccountModel deleteLogic(String id, AccountModel request);

  /**
   * @param number
   * @return
   */
  Optional<AccountModel> findByNumber(String number);
  
  /**
   * @param numbers
   * @return
   */
  List<AccountModel> findByNumbers(List<String> numbers);

  /**
   * @param accountEvent
   */
  void updateAccountBalance(AccountEvent accountEvent);
}
