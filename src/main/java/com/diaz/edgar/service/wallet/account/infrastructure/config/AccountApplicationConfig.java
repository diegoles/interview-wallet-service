/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.diaz.edgar.service.wallet.account.application.factory.AccountServiceFactory;
import com.diaz.edgar.service.wallet.account.application.service.AccountPersistService;
import com.diaz.edgar.service.wallet.account.application.service.AccountSearchService;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import com.diaz.edgar.service.wallet.account.infrastructure.adapter.AccountJpaRepositoryAdapter;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@Configuration
@RequiredArgsConstructor
public class AccountApplicationConfig {

  private final AccountServiceFactory accountServiceFactory;

  @Bean
  AccountSearchService accountSearchService(AccountRepositoryPort accountRepositoryPort) {
    return accountServiceFactory.accountSearchService(accountRepositoryPort);
  }

  @Bean
  AccountPersistService accountPersistService(AccountRepositoryPort accountRepositoryPort) {
    return accountServiceFactory.accountPersistService(accountRepositoryPort);
  }

  @Bean
  AccountRepositoryPort accountRepositoryPort(
      AccountJpaRepositoryAdapter accountJpaRepositoryAdapter) {
    return accountJpaRepositoryAdapter;
  }

}
