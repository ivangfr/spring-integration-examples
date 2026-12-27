package com.ivanfranchin.springintegrationshell.command;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ivanfranchin.springintegrationshell.dto.CalculatorApiRequest;
import com.ivanfranchin.springintegrationshell.dto.FileInfoRequest;
import com.ivanfranchin.springintegrationshell.dto.GreetingRequest;
import com.ivanfranchin.springintegrationshell.integration.IntegrationGateway;
import java.io.File;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
class SpringIntegrationCommandsTests {

  @Mock private IntegrationGateway integrationGateway;

  private SpringIntegrationCommands springIntegrationCommands;

  @BeforeEach
  void setUp() {
    springIntegrationCommands = new SpringIntegrationCommands(integrationGateway);
    ReflectionTestUtils.setField(springIntegrationCommands, "outboundPath", "target");
  }

  @Test
  void testAdd() {
    when(integrationGateway.sendMessage(any())).thenReturn("3");

    String result = springIntegrationCommands.add(BigDecimal.valueOf(1), BigDecimal.valueOf(2));

    assertThat(result).isEqualTo("3");
    verify(integrationGateway)
        .sendMessage(
            new CalculatorApiRequest(
                CalculatorApiRequest.Type.ADD, BigDecimal.valueOf(1), BigDecimal.valueOf(2)));
  }

  @Test
  void testSubtract() {
    when(integrationGateway.sendMessage(any())).thenReturn("3");

    String result =
        springIntegrationCommands.subtract(BigDecimal.valueOf(5), BigDecimal.valueOf(2));

    assertThat(result).isEqualTo("3");
    verify(integrationGateway)
        .sendMessage(
            new CalculatorApiRequest(
                CalculatorApiRequest.Type.SUBTRACT, BigDecimal.valueOf(5), BigDecimal.valueOf(2)));
  }

  @Test
  void testDivide() {
    when(integrationGateway.sendMessage(any())).thenReturn("3.5");

    String result = springIntegrationCommands.divide(BigDecimal.valueOf(7), BigDecimal.valueOf(2));

    assertThat(result).isEqualTo("3.5");
    verify(integrationGateway)
        .sendMessage(
            new CalculatorApiRequest(
                CalculatorApiRequest.Type.DIVIDE, BigDecimal.valueOf(7), BigDecimal.valueOf(2)));
  }

  @Test
  void testMultiply() {
    when(integrationGateway.sendMessage(any())).thenReturn("6");

    String result =
        springIntegrationCommands.multiply(BigDecimal.valueOf(3), BigDecimal.valueOf(2));

    assertThat(result).isEqualTo("6");
    verify(integrationGateway)
        .sendMessage(
            new CalculatorApiRequest(
                CalculatorApiRequest.Type.MULTIPLY, BigDecimal.valueOf(3), BigDecimal.valueOf(2)));
  }

  @Test
  void testAddWhenErrorOccurs() {
    when(integrationGateway.sendMessage(any())).thenThrow(new IllegalStateException("oops"));

    String result = springIntegrationCommands.add(BigDecimal.valueOf(1), BigDecimal.valueOf(2));

    assertThat(result).isEqualTo("Error: oops");
  }

  @Test
  void testGreet() {
    when(integrationGateway.sendMessage(any())).thenReturn("Good morning Ivan!");

    String result = springIntegrationCommands.greet("Ivan");

    assertThat(result).isEqualTo("Good morning Ivan!");
    verify(integrationGateway).sendMessage(new GreetingRequest("Ivan"));
  }

  @Test
  void testGetInfoFromFile() {
    when(integrationGateway.sendMessage(any())).thenReturn("Info about test.txt");

    String result = springIntegrationCommands.getInfoFromFile("test.txt");

    assertThat(result).isEqualTo("Info about test.txt");
    verify(integrationGateway).sendMessage(new FileInfoRequest("test.txt"));
  }

  @Test
  void testWriteToFile() {
    String result = springIntegrationCommands.writeToFile("test.txt", "content");

    assertThat(result).isEqualTo("Content written to file successfully.");
    verify(integrationGateway).writeToFile(eq("test.txt"), eq(new File("target")), eq("content"));
  }

  @Test
  void testWriteToFileWhenErrorOccurs() {
    doThrow(new IllegalStateException("oops"))
        .when(integrationGateway)
        .writeToFile(any(), any(), any());

    String result = springIntegrationCommands.writeToFile("test.txt", "content");

    assertThat(result).isEqualTo("Error: oops");
  }
}
