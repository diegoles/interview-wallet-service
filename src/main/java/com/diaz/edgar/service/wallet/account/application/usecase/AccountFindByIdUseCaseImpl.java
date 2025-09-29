/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.wallet.account.application.exception.AccountNotFoundException;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindByIdUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountFindByIdUseCaseImpl implements AccountFindByIdUseCase {

  private final AccountRepositoryPort accountRepositoryPort;

  @Override
  public Optional<AccountModel> findById(String id) {
    Optional<AccountModel> findById = accountRepositoryPort.findById(id);
    if (findById.isEmpty()) {
      throw new AccountNotFoundException("Entity not found");
    }
    return findById;
  }

}
