package com.ivanfranchin.springintegrationshell;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
    properties = {"spring.shell.interactive.enabled=false", "application.outbound.path=target"})
class SpringIntegrationShellApplicationTests {

  @Test
  void contextLoads() {}
}
