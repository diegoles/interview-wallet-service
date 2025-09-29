/**
 * 
 */
package com.diaz.edgar.service.wallet.account.domain.port.in;

import java.util.Optional;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;

/**
 * @author Edgar Diaz
 */
public interface AccountFindByIdUseCase {
  /**
   * @param id
   * @return
   */
  Optional<AccountModel> findById(String id);
}
