/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;

/**
 * @author Edgar Diaz
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
class MovementControllerTest {

  @Autowired
  private MockMvc mockMvc;

  private ObjectMapper objectMapper;

  @BeforeEach
  public void setup() {
    objectMapper = new ObjectMapper();
  }

  @Test
  void testFindAll() throws Exception {
    mockMvc.perform(get("/movimientos/all")).andExpect(status().isOk());
  }

  @Test
  void testFindById() throws Exception {
    mockMvc.perform(get("/movimientos/dfe2c86b-12f0-4d14-8d1b-d1d8a2b2a645"))
        .andExpect(status().isOk());
  }

  @Test
  void testDeleteLogic() throws Exception {
    mockMvc.perform(put("/movimientos/delete/dfe2c86b-12f0-4d14-8d1b-d1d8a2b2a645"))
        .andExpect(status().isOk());
  }

  @Test
  void testEdit() throws Exception {

    // Create a sample MovementModel object
    MovementModel movement = MovementModel.builder() //
        .id("dfe2c86b-12f0-4d14-8d1b-d1d8a2b2a645") //
        .type("AHORROS") //
        .movementValue(new BigDecimal("100.00")) //
        .balance(new BigDecimal("1000.00")) //
        .status(Boolean.TRUE) //
        .movement("Test Movement") //
        .accountNumber("585545").build();

    String jsonBody = objectMapper.writeValueAsString(movement);

    mockMvc
        .perform(put("/movimientos/dfe2c86b-12f0-4d14-8d1b-d1d8a2b2a645")
            .contentType(MediaType.APPLICATION_JSON) //
            .content(jsonBody)) //
        .andExpect(status().isOk());
  }

}
