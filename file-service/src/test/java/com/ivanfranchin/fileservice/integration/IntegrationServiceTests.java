package com.ivanfranchin.fileservice.integration;

import static org.mockito.Mockito.verify;

import com.ivanfranchin.fileservice.myfile.MyFileService;
import com.ivanfranchin.fileservice.myfile.model.MyFile;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.integration.file.FileHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

@ExtendWith(MockitoExtension.class)
class IntegrationServiceTests {

  @Mock private MyFileService myFileService;

  @Test
  void testLogHandlerSavesFileFromMessage() {
    IntegrationService integrationService = new IntegrationService(myFileService);
    Message<String> message =
        MessageBuilder.withPayload("content").setHeader(FileHeaders.FILENAME, "test.txt").build();

    integrationService.logHandler(message);

    verify(myFileService).saveFile(new MyFile("test.txt", "content"));
  }
}
