/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.diaz.edgar.service.wallet.movement.application.exception.MovementValidationException;
import com.diaz.edgar.service.wallet.movement.application.service.MovementPersistService;
import com.diaz.edgar.service.wallet.movement.application.service.MovementSearchService;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementReportModel;
import lombok.RequiredArgsConstructor;

/**
 * @author Edgar Diaz
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/movimientos")
public class MovementController {

  private final MovementSearchService searchService;
  private final MovementPersistService persistService;


  @PostMapping()
  public ResponseEntity<MovementModel> create(@RequestBody MovementModel model,
      BindingResult bindingResult) {
    handleError(bindingResult);
    MovementModel created = persistService.save(model);
    return ResponseEntity.created(URI.create("/find/".concat(created.getId()))).build();
  }

  @GetMapping("/all")
  public ResponseEntity<List<MovementModel>> findAll() {
    List<MovementModel> findAll = searchService.findAll();
    return ResponseEntity.ok(findAll);
  }

  @GetMapping("/{id}")
  public ResponseEntity<MovementModel> findById(@PathVariable(name = "id") String id) {
    Optional<MovementModel> findById = searchService.findById(id);
    return ResponseEntity.ok(findById.orElse(null));
  }

  @PutMapping("/{id}")
  public ResponseEntity<MovementModel> editById(@PathVariable(name = "id") String id,
      @RequestBody MovementModel request, BindingResult bindingResult) {
    handleError(bindingResult);
    MovementModel edit = persistService.edit(id, request);
    return ResponseEntity.ok(edit);
  }

  @PutMapping("/delete/{id}")
  public ResponseEntity<MovementModel> deleteByIdLogic(@PathVariable(name = "id") String id) {
    MovementModel edit = persistService.deleteLogic(id);
    return ResponseEntity.ok(edit);
  }

  @GetMapping("/reportes")
  public ResponseEntity<List<MovementReportModel>> report(
      @RequestParam(name = "rangeDate") String rangeDate,
      @RequestParam(name = "clientName") String clientName) {
    List<MovementReportModel> report = searchService.findMovementsReport(rangeDate, clientName);
    return ResponseEntity.ok(report);
  }

  private void handleError(BindingResult bindingResult) {
    if (bindingResult.hasErrors()) {
      Map<String, String> errors = new HashMap<>();
      bindingResult.getFieldErrors().stream()
          .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

      throw new MovementValidationException(errors);
    }
  }
}
