package com.ivanfranchin.fileservice.myfile;

import static org.mockito.Mockito.when;

import com.ivanfranchin.fileservice.myfile.exception.MyFileNotFoundException;
import com.ivanfranchin.fileservice.myfile.model.MyFile;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;

@WebMvcTest(FileController.class)
@AutoConfigureRestTestClient
class FileControllerTests {

  @Autowired private RestTestClient restTestClient;

  @MockitoBean private MyFileService myFileService;

  @Test
  void testGetFileWhenFileExists() throws Exception {
    MyFile myFile = new MyFile("test.txt", "content");
    when(myFileService.getFile("test.txt")).thenReturn(myFile);

    restTestClient
        .get()
        .uri("/api/files/test.txt")
        .exchange()
        .expectStatus()
        .isOk()
        .expectBody()
        .jsonPath("$.filename")
        .isEqualTo("test.txt")
        .jsonPath("$.content")
        .isEqualTo("content");
  }

  @Test
  void testGetFileWhenFileDoesNotExist() throws Exception {
    when(myFileService.getFile("test.txt"))
        .thenThrow(new MyFileNotFoundException("File with name 'test.txt' not found"));

    restTestClient.get().uri("/api/files/test.txt").exchange().expectStatus().isNotFound();
  }
}
