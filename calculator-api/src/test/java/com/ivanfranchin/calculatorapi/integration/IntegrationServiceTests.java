package com.ivanfranchin.calculatorapi.integration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.ivanfranchin.calculatorapi.calculator.OperationRequest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

class IntegrationServiceTests {

  private final IntegrationService integrationService = new IntegrationService();

  @Test
  void testAddHandler() {
    BigDecimal result =
        integrationService.addHandler(
            new OperationRequest(
                OperationRequest.Type.ADD, BigDecimal.valueOf(1), BigDecimal.valueOf(2)));

    assertThat(result).isEqualByComparingTo(BigDecimal.valueOf(3));
  }

  @Test
  void testSubtractHandler() {
    BigDecimal result =
        integrationService.subtractHandler(
            new OperationRequest(
                OperationRequest.Type.SUBTRACT, BigDecimal.valueOf(5), BigDecimal.valueOf(2)));

    assertThat(result).isEqualByComparingTo(BigDecimal.valueOf(3));
  }

  @Test
  void testMultiplyHandler() {
    BigDecimal result =
        integrationService.multiplyHandler(
            new OperationRequest(
                OperationRequest.Type.MULTIPLY, BigDecimal.valueOf(3), BigDecimal.valueOf(2)));

    assertThat(result).isEqualByComparingTo(BigDecimal.valueOf(6));
  }

  @Test
  void testDivideHandler() {
    BigDecimal result =
        integrationService.divideHandler(
            new OperationRequest(
                OperationRequest.Type.DIVIDE, BigDecimal.valueOf(7), BigDecimal.valueOf(2)));

    assertThat(result).isEqualByComparingTo(new BigDecimal("3.5"));
  }

  @Test
  void testDivideHandlerRoundsToTwoDecimalPlaces() {
    BigDecimal result =
        integrationService.divideHandler(
            new OperationRequest(
                OperationRequest.Type.DIVIDE, BigDecimal.valueOf(1), BigDecimal.valueOf(3)));

    assertThat(result).isEqualByComparingTo(new BigDecimal("0.33"));
  }

  @Test
  void testDivideHandlerByZeroThrowsBadRequest() {
    assertThatThrownBy(() ->
            integrationService.divideHandler(
                new OperationRequest(
                    OperationRequest.Type.DIVIDE, BigDecimal.valueOf(1), BigDecimal.valueOf(0))))
        .isInstanceOf(ResponseStatusException.class)
        .hasFieldOrPropertyWithValue("statusCode", HttpStatus.BAD_REQUEST)
        .hasRootCauseInstanceOf(ArithmeticException.class);
  }
}
