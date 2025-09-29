/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.port.in;

import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;

/**
 * @author Edgar Diaz
 */
public interface AccountEditUseCase {
  /**
   * @param request
   * @return
   */
  AccountModel edit(String id, AccountModel request);
}
