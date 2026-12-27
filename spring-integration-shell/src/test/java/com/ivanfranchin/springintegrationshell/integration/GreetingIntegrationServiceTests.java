package com.ivanfranchin.springintegrationshell.integration;

import static org.assertj.core.api.Assertions.assertThat;

import com.ivanfranchin.springintegrationshell.dto.GreetingRequest;
import org.junit.jupiter.api.Test;

class GreetingIntegrationServiceTests {

  private final GreetingIntegrationService greetingIntegrationService =
      new GreetingIntegrationService();

  @Test
  void testGreetingHandler() {
    String greeting = greetingIntegrationService.greetingHandler(new GreetingRequest("Ivan"));

    assertThat(greeting).matches("Good (morning|afternoon|evening) Ivan!");
  }
}
