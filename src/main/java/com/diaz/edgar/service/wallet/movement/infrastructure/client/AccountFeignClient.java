/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.diaz.edgar.service.wallet.movement.domain.dto.AccountEvent;

/**
 * @author Edgar Diaz
 */
@FeignClient(name = "interview-wallet-service")
public interface AccountFeignClient {

  @GetMapping("/cuentas/number/{number}")
  AccountEvent findByNumber(@PathVariable(name = "number", required = true) String number);

  @PostMapping("/cuentas/numbers")
  List<AccountEvent> findByNumbers(@RequestBody List<String> numbers);
}
