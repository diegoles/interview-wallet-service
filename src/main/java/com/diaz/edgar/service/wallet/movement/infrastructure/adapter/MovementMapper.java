/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.adapter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.infrastructure.entity.MovementEntity;

/**
 * @author Edgar Diaz
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MovementMapper {

  MovementEntity fromModelToEntity(MovementModel model);

  MovementModel fromEntityToModel(MovementEntity entity);
}
