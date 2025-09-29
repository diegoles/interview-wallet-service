/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.port.in;

import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;

/**
 * @author Edgar Diaz
 */
public interface AccountSaveUseCase {

  /**
   * @param request
   * @return
   */
  AccountModel save(AccountModel request);
}
