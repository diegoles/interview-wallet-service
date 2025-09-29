/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.usecase;

import java.util.List;
import org.apache.commons.collections4.CollectionUtils;
import com.diaz.edgar.service.wallet.account.application.exception.AccountNotFoundException;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.in.AccountFindByNumbersUseCase;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class AccountFindByNumbersUseCaseImpl implements AccountFindByNumbersUseCase {

  private final AccountRepositoryPort accountRepositoryPort;

  @Override
  public List<AccountModel> findByNumbers(List<String> numbers) {
    List<AccountModel> byNumbers = accountRepositoryPort.findByNumbers(numbers);
    if (CollectionUtils.isEmpty(byNumbers)) {
      throw new AccountNotFoundException("Account not found");
    }
    return byNumbers;
  }

}
