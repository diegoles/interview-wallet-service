/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.service;

import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountDeleteLogicUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountEditUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountSaveUseCase;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountPersistService
    implements AccountSaveUseCase, AccountEditUseCase, AccountDeleteLogicUseCase {

  private final AccountSaveUseCase accountSaveUseCase;
  private final AccountEditUseCase accountEditUseCase;
  private final AccountDeleteLogicUseCase accountDeleteLogicUseCase;

  @Override
  public AccountModel deleteLogic(String id) {
    return accountDeleteLogicUseCase.deleteLogic(id);
  }

  @Override
  public AccountModel edit(String id, AccountModel request) {
    return accountEditUseCase.edit(id, request);
  }

  @Override
  public AccountModel save(AccountModel request) {
    return accountSaveUseCase.save(request);
  }

}
