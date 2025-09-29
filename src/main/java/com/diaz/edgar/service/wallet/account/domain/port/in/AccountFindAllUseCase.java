/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.port.in;

import java.util.List;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;

/**
 * @author Edgar Diaz
 */
public interface AccountFindAllUseCase {

  /**
   * @return
   */
  List<AccountModel> findAll();
}
