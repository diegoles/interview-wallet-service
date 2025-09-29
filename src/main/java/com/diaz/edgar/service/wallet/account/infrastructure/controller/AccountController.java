/**
 * 
 */
package com.diaz.edgar.service.wallet.account.infrastructure.controller;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.diaz.edgar.service.wallet.account.application.exception.AccountValidationException;
import com.diaz.edgar.service.wallet.account.application.service.AccountPersistService;
import com.diaz.edgar.service.wallet.account.application.service.AccountSearchService;
import com.diaz.edgar.service.wallet.account.domain.model.AccountModel;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/cuentas")
public class AccountController {

  private final AccountSearchService searchService;
  private final AccountPersistService persistService;


  @PostMapping()
  public ResponseEntity<AccountModel> create(@RequestBody AccountModel model,
      BindingResult bindingResult) {
    handleError(bindingResult);
    AccountModel created = persistService.save(model);
    return ResponseEntity.created(URI.create("/find/".concat(created.getId()))).build();
  }

  @GetMapping("/all")
  public ResponseEntity<List<AccountModel>> findAll() {
    List<AccountModel> findAll = searchService.findAll();
    return ResponseEntity.ok(findAll);
  }

  @GetMapping("/{id}")
  public ResponseEntity<AccountModel> findById(@PathVariable(name = "id") String id) {
    Optional<AccountModel> findById = searchService.findById(id);
    return ResponseEntity.ok(findById.orElse(null));
  }

  @PutMapping("/{id}")
  public ResponseEntity<AccountModel> editById(@PathVariable(name = "id") String id,
      @RequestBody AccountModel request, BindingResult bindingResult) {
    handleError(bindingResult);
    AccountModel edit = persistService.edit(id, request);
    return ResponseEntity.ok(edit);
  }

  @PutMapping("/delete/{id}")
  public ResponseEntity<AccountModel> deleteByIdLogic(@PathVariable(name = "id") String id) {
    AccountModel edit = persistService.deleteLogic(id);
    return ResponseEntity.ok(edit);
  }

  @GetMapping("/number/{number}")
  ResponseEntity<AccountModel> findByNumber(
      @PathVariable(name = "number", required = true) String number) {
    return ResponseEntity.ok(searchService.findByNumber(number));
  }

  @PostMapping("/numbers")
  ResponseEntity<List<AccountModel>> findByNumbers(@RequestBody List<String> numbers) {
    return ResponseEntity.ok(searchService.findByNumbers(numbers));
  }

  private void handleError(BindingResult bindingResult) {
    if (bindingResult.hasErrors()) {
      Map<String, String> errors = new HashMap<>();
      bindingResult.getFieldErrors().stream()
          .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

      throw new AccountValidationException(errors);
    }
  }
}
