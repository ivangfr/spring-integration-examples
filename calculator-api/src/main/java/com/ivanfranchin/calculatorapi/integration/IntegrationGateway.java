package com.ivanfranchin.calculatorapi.integration;

import com.ivanfranchin.calculatorapi.calculator.OperationRequest;
import java.math.BigDecimal;
import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;

@MessagingGateway
public interface IntegrationGateway {

  @Gateway(requestChannel = "gatewayChannel")
  BigDecimal sendMessage(OperationRequest operationRequest);
}
