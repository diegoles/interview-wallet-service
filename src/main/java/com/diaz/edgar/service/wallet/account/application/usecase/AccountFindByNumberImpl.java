/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.usecase;

import java.util.Optional;
import com.diaz.edgar.service.wallet.account.application.exception.AccountNotFoundException;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindByNumber;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountFindByNumberImpl implements AccountFindByNumber {

  private final AccountRepositoryPort accountRepositoryPort;

  @Override
  public AccountModel findByNumber(String number) {
    Optional<AccountModel> byNumber = accountRepositoryPort.findByNumber(number);
    if (byNumber.isEmpty()) {
      throw new AccountNotFoundException("Account not found");
    }
    return byNumber.get();
  }

}
