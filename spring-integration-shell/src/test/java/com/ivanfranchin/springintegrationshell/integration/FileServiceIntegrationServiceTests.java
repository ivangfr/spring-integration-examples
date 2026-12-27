package com.ivanfranchin.springintegrationshell.integration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ivanfranchin.springintegrationshell.client.FileServiceClient;
import com.ivanfranchin.springintegrationshell.dto.FileInfoRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FileServiceIntegrationServiceTests {

  @Mock private FileServiceClient fileServiceClient;

  @InjectMocks private FileServiceIntegrationService fileServiceIntegrationService;

  @Test
  void testFileInfoHandler() {
    FileInfoRequest fileInfoRequest = new FileInfoRequest("test.txt");
    when(fileServiceClient.getFile("test.txt")).thenReturn("Info about test.txt");

    String result = fileServiceIntegrationService.fileInfoHandler(fileInfoRequest);

    assertThat(result).isEqualTo("Info about test.txt");
    verify(fileServiceClient).getFile("test.txt");
  }
}
