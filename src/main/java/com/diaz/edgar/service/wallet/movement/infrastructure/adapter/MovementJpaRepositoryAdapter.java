/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.adapter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import com.diaz.edgar.service.wallet.movement.domain.dto.AccountEvent;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import com.diaz.edgar.service.wallet.movement.infrastructure.client.AccountFeignClient;
import com.diaz.edgar.service.wallet.movement.infrastructure.entity.MovementEntity;
import com.diaz.edgar.service.wallet.movement.infrastructure.repository.MovementJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Edgar Diaz
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MovementJpaRepositoryAdapter implements MovementRepositoryPort {

  private final MovementMapper mapper;
  private final MovementJpaRepository jpaRepository;
  private final AccountFeignClient accountFeignClient;
  private final KafkaTemplate<String, AccountEvent> kafkaTemplate;

  @Transactional
  @Override
  public MovementModel save(MovementModel request) {
    MovementEntity entity = mapper.fromModelToEntity(request);
    MovementEntity saved = jpaRepository.save(entity);
    return mapper.fromEntityToModel(saved);
  }

  @Transactional(readOnly = true)
  @Override
  public List<MovementModel> findAll() {
    List<MovementEntity> all = jpaRepository.findAll();
    return all.stream().map(mapper::fromEntityToModel).toList();
  }

  @Transactional(readOnly = true)
  @Override
  public Optional<MovementModel> findById(String id) {
    final Optional<MovementEntity> findById = jpaRepository.findById(id);
    if (findById.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(mapper.fromEntityToModel(findById.get()));
  }

  @Transactional
  @Override
  public MovementModel edit(MovementModel request) {
    MovementEntity entity = mapper.fromModelToEntity(request);
    MovementEntity saved = jpaRepository.save(entity);
    return mapper.fromEntityToModel(saved);
  }

  @Transactional
  @Override
  public MovementModel deleteLogic(String id, MovementModel request) {
    MovementEntity entity = mapper.fromModelToEntity(request);
    MovementEntity saved = jpaRepository.save(entity);
    return mapper.fromEntityToModel(saved);
  }

  @Override
  public AccountEvent findAccountByNumber(String number) {
    return accountFeignClient.findByNumber(number);
  }
  
  @Override
  public List<AccountEvent> findAccountByNumbers(List<String> numbers) {
    return accountFeignClient.findByNumbers(numbers);
  }

  @Override
  public void notifyNewBalance(AccountEvent accountEvent) {
    log.info("Send the new balance to the account");
    kafkaTemplate.send("account-new-balance", accountEvent);
  }

  @Transactional
  @Override
  public List<MovementModel> findByRangeDate(LocalDateTime startDate, LocalDateTime endDate) {
    List<MovementEntity> byDateBetween = jpaRepository.findByDateBetween(startDate, endDate);
    return byDateBetween.stream().map(mapper::fromEntityToModel).toList();
  }

}
