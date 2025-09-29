/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.wallet.account.application.exception.AccountNotFoundException;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountDeleteLogicUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountDeleteLogicUseCaseImpl implements AccountDeleteLogicUseCase {

  private final AccountRepositoryPort accountRepositoryPort;

  @Override
  public AccountModel deleteLogic(String id) {
    Optional<AccountModel> byId = accountRepositoryPort.findById(id);
    if (byId.isEmpty()) {
      throw new AccountNotFoundException("Account not found");
    }

    AccountModel clientModel = byId.get();
    clientModel.setStatus(Boolean.FALSE);
    return accountRepositoryPort.deleteLogic(id, clientModel);
  }

}
