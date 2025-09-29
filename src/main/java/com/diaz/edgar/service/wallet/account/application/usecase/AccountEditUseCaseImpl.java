/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.wallet.account.application.exception.AccountNotFoundException;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountEditUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountEditUseCaseImpl implements AccountEditUseCase {

  private final AccountRepositoryPort accountRepositoryPort;

  @Override
  public AccountModel edit(String id, AccountModel request) {
    Optional<AccountModel> byId = accountRepositoryPort.findById(id);
    if (byId.isEmpty()) {
      throw new AccountNotFoundException("Client not found");
    }

    AccountModel accountModel = byId.get();
    accountModel.setClientName(request.getClientName());
    accountModel.setBalance(request.getBalance());
    accountModel.setNumber(request.getNumber());
    accountModel.setStatus(request.getStatus());
    accountModel.setType(request.getType());
    accountModel.setStatus(request.getStatus());

    return accountRepositoryPort.edit(accountModel);
  }

}
