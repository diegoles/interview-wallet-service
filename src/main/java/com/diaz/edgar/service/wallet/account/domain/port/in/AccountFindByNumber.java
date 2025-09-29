/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.port.in;

import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;

/**
 * @author Edgar Diaz
 */
public interface AccountFindByNumber {

  /**
   * @param number
   * @return
   */
  AccountModel findByNumber(String number);
}
