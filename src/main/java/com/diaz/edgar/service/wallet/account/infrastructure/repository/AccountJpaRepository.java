/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.diaz.edgar.service.wallet.account.infrastructure.entity.AccountEntity;

/**
 * @author Edgar Diaz
 */
@Repository
public interface AccountJpaRepository extends JpaRepository<AccountEntity, String> {

  Optional<AccountEntity> findByNumber(String number);

  List<AccountEntity> findByNumberIn(List<String> numbers);
}
