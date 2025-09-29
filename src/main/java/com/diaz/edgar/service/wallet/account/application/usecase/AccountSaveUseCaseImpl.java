/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.usecase;

import java.util.UUID;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountSaveUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountSaveUseCaseImpl implements AccountSaveUseCase {

  private final AccountRepositoryPort accountRepositoryPort;

  @Override
  public AccountModel save(AccountModel request) {
    request.setId(UUID.randomUUID().toString());
    request.setStatus(Boolean.TRUE);
    return accountRepositoryPort.save(request);
  }

}
