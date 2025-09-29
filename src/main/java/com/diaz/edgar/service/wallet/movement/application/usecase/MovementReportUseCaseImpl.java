/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.application.usecase;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import com.diaz.edgar.service.wallet.movement.domain.dto.AccountEvent;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementReportModel;
import com.diaz.edgar.service.wallet.movement.domain.port.in.MovementReportUseCase;
import com.diaz.edgar.service.wallet.movement.domain.port.out.MovementRepositoryPort;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
public class MovementReportUseCaseImpl implements MovementReportUseCase {

  private final MovementRepositoryPort movementRepositoryPort;

  @Override
  public List<MovementReportModel> findMovementsReport(String rangeDate, String clientName) {
    // Get the movements list by range date
    List<MovementModel> movementsByRangeDate = findMovementsByRangeDate(rangeDate);
    // Get the accounts related for the movements
    List<AccountEvent> accountsOfMovements =
        findAccountsOfMovements(movementsByRangeDate, clientName);
    // Match the information in the result
    Map<String, AccountEvent> accountEventMap = accountsOfMovements.stream()
        .collect(Collectors.toMap(AccountEvent::getNumber, Function.identity()));

    return movementsByRangeDate.stream() //
        .map(movement -> {
          AccountEvent accountEvent = accountEventMap.get(movement.getAccountNumber());
          if (Objects.isNull(accountEvent)) {
            return null;
          }
          return MovementReportModel.builder() //
              .accountBalance(accountEvent.getBalance()) //
              .accountNumber(accountEvent.getNumber()) //
              .accountType(accountEvent.getType()) //
              .balance(movement.getBalance()) //
              .clientName(accountEvent.getClientName()) //
              .date(movement.getDate()) //
              .movementStatus(movement.getStatus()) //
              .movementValue(movement.getMovementValue()) //
              .build();
        })//
        .filter(Objects::nonNull) //
        .toList();
  }

  private List<MovementModel> findMovementsByRangeDate(String rangeDate) {
    String[] dates = StringUtils.split(rangeDate, ",");

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    LocalDateTime startTime = LocalDateTime.parse(dates[0], formatter);
    LocalDateTime endTime = LocalDateTime.parse(dates[1], formatter);

    return movementRepositoryPort.findByRangeDate(startTime, endTime);
  }

  private List<AccountEvent> findAccountsOfMovements(List<MovementModel> movementsByRangeDate,
      String clientName) {

    List<String> accountNumbers =
        movementsByRangeDate.stream().map(MovementModel::getAccountNumber).distinct().toList();
    List<AccountEvent> accountByNumbers =
        movementRepositoryPort.findAccountByNumbers(accountNumbers);

    if (StringUtils.isNotBlank(clientName)) {
      return accountByNumbers.stream()
          .filter(ac -> StringUtils.equalsIgnoreCase(clientName, ac.getClientName())).toList();
    }

    return accountByNumbers;

  }

}
