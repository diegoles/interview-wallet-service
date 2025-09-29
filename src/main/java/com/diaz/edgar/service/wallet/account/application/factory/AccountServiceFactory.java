/**
 * 
 */
package com.diaz.edgar.service.wallet.account.application.factory;

import com.diaz.edgar.service.wallet.account.application.service.AccountPersistService;
import com.diaz.edgar.service.wallet.account.application.service.AccountSearchService;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;

/**
 * @author Edgar Diaz
 */
public interface AccountServiceFactory {

  /**
   * @param accountRepositoryPort
   * @return
   */
  AccountPersistService accountPersistService(AccountRepositoryPort accountRepositoryPort);


  /**
   * @param accountRepositoryPort
   * @return
   */
  AccountSearchService accountSearchService(AccountRepositoryPort accountRepositoryPort);

}
