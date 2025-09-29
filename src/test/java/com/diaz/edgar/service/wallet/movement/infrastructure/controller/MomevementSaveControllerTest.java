/**
 * 
 */
package com.diaz.edgar.service.wallet.movement.infrastructure.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.diaz.edgar.service.wallet.movement.application.service.MovementPersistService;
import com.diaz.edgar.service.wallet.movement.application.service.MovementSearchService;
import com.diaz.edgar.service.wallet.movement.domain.model.MovementModel;

/**
 * @author Edgar Diaz
 */
@WebMvcTest(MovementController.class)
class MomevementSaveControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private MovementPersistService movementPersistService;

  @MockBean
  private MovementSearchService movementSearchService;

  private ObjectMapper objectMapper;

  @BeforeEach
  public void setup() {
    objectMapper = new ObjectMapper();
  }

  @Test
  void testCreateMovement() throws Exception {
    // Create a sample MovementModel object
    MovementModel movement = MovementModel.builder() //
        .id("123") //
        .type("AHORROS") //
        .movementValue(new BigDecimal("100.00")) //
        .balance(new BigDecimal("1000.00")) //
        .status(Boolean.TRUE) //
        .movement("Test Movement") //
        .accountNumber("585545").build();

    // Mock the save method to return the created object
    when(movementPersistService.save(any(MovementModel.class))).thenReturn(movement);

    // Convert the MovementModel object to JSON
    String jsonBody = objectMapper.writeValueAsString(movement);

    // Perform the POST request with the JSON body
    mockMvc.perform(post("/movimientos") //
        .contentType(MediaType.APPLICATION_JSON) //
        .content(jsonBody)) //
        .andExpect(status().isCreated()) //
        .andExpect(header().string("Location", "/find/123")); // Verify
                                                              // header
  }

}
