/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.usecase;

import java.util.List;
import org.apache.commons.collections4.CollectionUtils;
import com.diaz.edgar.service.wallet.account.application.exception.AccountNotFoundException;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindAllUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountFindAllUseCaseImpl implements AccountFindAllUseCase {

  private final AccountRepositoryPort accountRepositoryPort;

  @Override
  public List<AccountModel> findAll() {
    List<AccountModel> findAll = accountRepositoryPort.findAll();
    if (CollectionUtils.isEmpty(findAll)) {
      throw new AccountNotFoundException("Clients not found");
    }
    return findAll;
  }

}
