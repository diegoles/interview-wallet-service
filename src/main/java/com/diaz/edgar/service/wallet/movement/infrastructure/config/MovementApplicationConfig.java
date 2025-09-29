/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.diaz.edgar.service.wallet.movement.application.factory.MovementServiceFactory;
import com.diaz.edgar.service.wallet.movement.application.service.MovementPersistService;
import com.diaz.edgar.service.wallet.movement.application.service.MovementSearchService;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import com.diaz.edgar.service.wallet.movement.infrastructure.adapter.MovementJpaRepositoryAdapter;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@Configuration
@RequiredArgsConstructor
public class MovementApplicationConfig {

  private final MovementServiceFactory movementServiceFactory;

  @Bean
  MovementSearchService movementSearchService(MovementRepositoryPort movementRepositoryPort) {
    return movementServiceFactory.movementSearchService(movementRepositoryPort);
  }

  @Bean
  MovementPersistService MovementPersistService(MovementRepositoryPort movementRepositoryPort) {
    return movementServiceFactory.movementPersistService(movementRepositoryPort);
  }

  @Bean
  MovementRepositoryPort movementRepositoryPort(
      MovementJpaRepositoryAdapter movementJpaRepositoryAdapter) {
    return movementJpaRepositoryAdapter;
  }

}
