/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.diaz.edgar.service.wallet.movement.infrastructure.entity.MovementEntity;

/**
 * @author Edgar Diaz
 */
@Repository
public interface MovementJpaRepository extends JpaRepository<MovementEntity, String> {

  List<MovementEntity> findByDateBetween(LocalDateTime startDate, LocalDateTime endDate);
}
