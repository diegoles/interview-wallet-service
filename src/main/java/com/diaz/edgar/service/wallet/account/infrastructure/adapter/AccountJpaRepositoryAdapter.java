/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.adapter;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import com.diaz.edgar.service.wallet.account.domain.dto.AccountEvent;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.domain.port.out.AccountRepositoryPort;
import com.diaz.edgar.service.wallet.account.infrastructure.entity.AccountEntity;
import com.diaz.edgar.service.wallet.account.infrastructure.repository.AccountJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Edgar Diaz
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AccountJpaRepositoryAdapter implements AccountRepositoryPort {

  private final AccountMapper mapper;
  private final AccountJpaRepository jpaRepository;

  @Transactional
  @Override
  public AccountModel save(AccountModel request) {
    AccountEntity entity = mapper.fromModelToEntity(request);
    AccountEntity saved = jpaRepository.save(entity);
    return mapper.fromEntityToModel(saved);
  }

  @Transactional(readOnly = true)
  @Override
  public List<AccountModel> findAll() {
    List<AccountEntity> all = jpaRepository.findAll();
    return all.stream().map(mapper::fromEntityToModel).toList();
  }

  @Transactional(readOnly = true)
  @Override
  public Optional<AccountModel> findById(String id) {
    final Optional<AccountEntity> findById = jpaRepository.findById(id);
    if (findById.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(mapper.fromEntityToModel(findById.get()));
  }

  @Transactional
  @Override
  public AccountModel edit(AccountModel request) {
    AccountEntity entity = mapper.fromModelToEntity(request);
    AccountEntity saved = jpaRepository.save(entity);
    return mapper.fromEntityToModel(saved);
  }

  @Transactional
  @Override
  public AccountModel deleteLogic(String id, AccountModel request) {
    AccountEntity entity = mapper.fromModelToEntity(request);
    AccountEntity saved = jpaRepository.save(entity);
    return mapper.fromEntityToModel(saved);
  }

  @Transactional(readOnly = true)
  @Override
  public Optional<AccountModel> findByNumber(String number) {
    Optional<AccountEntity> byNumber = jpaRepository.findByNumber(number);
    if (byNumber.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(mapper.fromEntityToModel(byNumber.get()));
  }

  @KafkaListener(topics = "account-new-balance")
  @Override
  public void updateAccountBalance(AccountEvent accountEvent) {
    log.info("Update the balance", accountEvent);
    Optional<AccountEntity> byNumber = jpaRepository.findByNumber(accountEvent.getNumber());
    if (byNumber.isPresent()) {
      AccountEntity updatable = byNumber.get();
      updatable.setBalance(accountEvent.getBalance());
      jpaRepository.save(updatable);
      log.info("The balance has been updated");
    }
  }

  @Override
  public List<AccountModel> findByNumbers(List<String> numbers) {
    List<AccountEntity> byNumberIn = jpaRepository.findByNumberIn(numbers);
    if (CollectionUtils.isEmpty(byNumberIn)) {
      return Collections.emptyList();
    }
    return byNumberIn.stream().map(mapper::fromEntityToModel).toList();
  }

}
