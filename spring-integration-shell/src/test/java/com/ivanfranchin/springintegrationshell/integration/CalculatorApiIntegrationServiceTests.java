package com.ivanfranchin.springintegrationshell.integration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ivanfranchin.springintegrationshell.client.CalculatorApiClient;
import com.ivanfranchin.springintegrationshell.dto.CalculatorApiRequest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CalculatorApiIntegrationServiceTests {

  @Mock private CalculatorApiClient calculatorApiClient;

  @InjectMocks private CalculatorApiIntegrationService calculatorApiIntegrationService;

  @Test
  void testCalculatorHandler() {
    CalculatorApiRequest calculatorApiRequest =
        new CalculatorApiRequest(
            CalculatorApiRequest.Type.ADD, BigDecimal.valueOf(1), BigDecimal.valueOf(2));
    when(calculatorApiClient.calculate(calculatorApiRequest)).thenReturn("3");

    String result = calculatorApiIntegrationService.calculatorHandler(calculatorApiRequest);

    assertThat(result).isEqualTo("3");
    verify(calculatorApiClient).calculate(calculatorApiRequest);
  }
}
