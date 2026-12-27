package com.ivanfranchin.calculatorapi;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class CalculatorApiApplicationTests {

  @Autowired private RestTestClient restTestClient;

  @Test
  void testAdd() {
    testCalculate("ADD", BigDecimal.valueOf(1), BigDecimal.valueOf(2), new BigDecimal("3"));
  }

  @Test
  void testSubtract() {
    testCalculate("SUBTRACT", BigDecimal.valueOf(5), BigDecimal.valueOf(2), new BigDecimal("3"));
  }

  @Test
  void testMultiply() {
    testCalculate("MULTIPLY", BigDecimal.valueOf(3), BigDecimal.valueOf(2), new BigDecimal("6"));
  }

  @Test
  void testDivide() {
    testCalculate("DIVIDE", BigDecimal.valueOf(7), BigDecimal.valueOf(2), new BigDecimal("3.5"));
  }

  @Test
  void testDivideByZeroReturnsBadRequest() {
    restTestClient
        .post()
        .uri("/api/calculate")
        .contentType(MediaType.APPLICATION_JSON)
        .body(Map.of("operation", "DIVIDE", "a", 1, "b", 0))
        .exchange()
        .expectStatus()
        .isBadRequest();
  }

  @Test
  void testCalculateWithValidationErrorReturnsBadRequest() {
    restTestClient
        .post()
        .uri("/api/calculate")
        .contentType(MediaType.APPLICATION_JSON)
        .body(Map.of("operation", "ADD"))
        .exchange()
        .expectStatus()
        .isBadRequest();
  }

  private void testCalculate(
      String operation, BigDecimal a, BigDecimal b, BigDecimal expectedResult) {
    restTestClient
        .post()
        .uri("/api/calculate")
        .contentType(MediaType.APPLICATION_JSON)
        .body(Map.of("operation", operation, "a", a, "b", b))
        .exchange()
        .expectStatus()
        .isCreated()
        .expectBody(BigDecimal.class)
        .consumeWith(
            result -> assertThat(result.getResponseBody()).isEqualByComparingTo(expectedResult));
  }
}
