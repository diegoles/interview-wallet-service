/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.service;

import java.util.List;
import java.util.Optional;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindAllUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindByIdUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindByNumber;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindByNumbersUseCase;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountSearchService implements AccountFindAllUseCase, AccountFindByIdUseCase,
    AccountFindByNumber, AccountFindByNumbersUseCase {

  private final AccountFindAllUseCase accountFindAllUseCase;
  private final AccountFindByIdUseCase accountFindByIdUseCase;
  private final AccountFindByNumber accountFindByNumber;
  private final AccountFindByNumbersUseCase accountFindByNumbersUseCase;

  @Override
  public Optional<AccountModel> findById(String id) {
    return accountFindByIdUseCase.findById(id);
  }

  @Override
  public List<AccountModel> findAll() {
    return accountFindAllUseCase.findAll();
  }

  @Override
  public AccountModel findByNumber(String number) {
    return accountFindByNumber.findByNumber(number);
  }

  @Override
  public List<AccountModel> findByNumbers(List<String> numbers) {
    return accountFindByNumbersUseCase.findByNumbers(numbers);
  }

}
