/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.usecase;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.StringUtils;
import com.diaz.edgar.service.wallet.movement.application.exception.MovementValidationException;
import com.diaz.edgar.service.wallet.movement.domain.dto.AccountEvent;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementSaveUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementSaveUseCaseImpl implements MovementSaveUseCase {

  private final MovementRepositoryPort movementRepositoryPort;

  @Override
  public MovementModel save(MovementModel request) {
    Map<String, String> errors = new HashMap<>();
    AccountEvent accountByNumber =
        findAccountByNumberWithHandlingErrors(request.getAccountNumber(), errors);

    if (accountByNumber == null) {
      errors.put("account-founded", "The account has not been found");
    } else {
      validateAccountStatus(accountByNumber, errors);
      validateAccountBalance(accountByNumber, request, errors);
    }

    if (!errors.isEmpty() || Objects.isNull(accountByNumber)) {
      throw new MovementValidationException(errors);
    }

    notifyAccountNewBalance(accountByNumber, request);
    // Set the previous balance before the update
    request.setBalance(accountByNumber.getBalance());
    return saveMovement(request);
  }


  private AccountEvent findAccountByNumberWithHandlingErrors(String accountNumber,
      Map<String, String> errors) {
    try {
      return movementRepositoryPort.findAccountByNumber(accountNumber);
    } catch (Exception e) {
      errors.put("account-found", "An error occurred while trying to find the account");
      return null;
    }
  }

  private void validateAccountStatus(AccountEvent account, Map<String, String> errors) {
    if (BooleanUtils.isFalse(account.getStatus())) {
      errors.put("account-inactive", "The account is not active");
    }
  }

  private void validateAccountBalance(AccountEvent account, MovementModel request,
      Map<String, String> errors) {
    if (StringUtils.containsIgnoreCase(request.getMovement(), "retiro")
        && account.getBalance().compareTo(request.getMovementValue()) < 0) {
      errors.put("account-balance", "The account has not enough balance");
    }
  }

  private MovementModel saveMovement(MovementModel request) {
    request.setId(UUID.randomUUID().toString());
    request.setStatus(Boolean.TRUE);
    request.setDate(LocalDateTime.now());
    return movementRepositoryPort.save(request);
  }

  private void notifyAccountNewBalance(AccountEvent accountEvent, MovementModel request) {
    BigDecimal balance = accountEvent.getBalance();
    BigDecimal newBalance = balance.add(request.getMovementValue());
    movementRepositoryPort.notifyNewBalance(
        new AccountEvent(accountEvent.getId(), accountEvent.getNumber(), accountEvent.getType(),
            newBalance, accountEvent.getStatus(), accountEvent.getClientName()));
  }

}
