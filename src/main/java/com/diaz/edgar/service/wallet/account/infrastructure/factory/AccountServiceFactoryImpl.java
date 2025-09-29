/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.factory;

import org.springframework.stereotype.Component;
import com.diaz.edgar.service.wallet.account.application.factory.AccountServiceFactory;
import com.diaz.edgar.service.wallet.account.application.service.AccountPersistService;
import com.diaz.edgar.service.wallet.account.application.service.AccountSearchService;
import com.diaz.edgar.service.wallet.account.application.usecase.AccountDeleteLogicUseCaseImpl;
import com.diaz.edgar.service.wallet.account.application.usecase.AccountEditUseCaseImpl;
import com.diaz.edgar.service.wallet.account.application.usecase.AccountFindAllUseCaseImpl;
import com.diaz.edgar.service.wallet.account.application.usecase.AccountFindByIdUseCaseImpl;
import com.diaz.edgar.service.wallet.account.application.usecase.AccountFindByNumberImpl;
import com.diaz.edgar.service.wallet.account.application.usecase.AccountFindByNumbersUseCaseImpl;
import com.diaz.edgar.service.wallet.account.application.usecase.AccountSaveUseCaseImpl;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;

/**
 * @author Edgar Diaz
 */
@Component
public class AccountServiceFactoryImpl implements AccountServiceFactory {

  @Override
  public AccountPersistService accountPersistService(AccountRepositoryPort accountRepositoryPort) {
    return new AccountPersistService(new AccountSaveUseCaseImpl(accountRepositoryPort),
        new AccountEditUseCaseImpl(accountRepositoryPort),
        new AccountDeleteLogicUseCaseImpl(accountRepositoryPort));
  }

  @Override
  public AccountSearchService accountSearchService(AccountRepositoryPort accountRepositoryPort) {
    return new AccountSearchService(new AccountFindAllUseCaseImpl(accountRepositoryPort),
        new AccountFindByIdUseCaseImpl(accountRepositoryPort),
        new AccountFindByNumberImpl(accountRepositoryPort),
        new AccountFindByNumbersUseCaseImpl(accountRepositoryPort));
  }

}
