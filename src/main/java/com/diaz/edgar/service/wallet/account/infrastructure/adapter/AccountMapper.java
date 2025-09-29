/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.adapter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import com.diaz.edgar.service.wallet.account.infrastructure.entity.AccountEntity;

/**
 * @author Edgar Diaz
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AccountMapper {

  AccountEntity fromModelToEntity(AccountModel model);

  AccountModel fromEntityToModel(AccountEntity entity);
}
