package com.ivanfranchin.fileservice.myfile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ivanfranchin.fileservice.myfile.exception.MyFileNotFoundException;
import com.ivanfranchin.fileservice.myfile.model.MyFile;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MyFileServiceTests {

  @Mock private MyFileRepository myFileRepository;

  @InjectMocks private MyFileService myFileService;

  @Test
  void testGetFileWhenFileExists() throws Exception {
    MyFile myFile = new MyFile("test.txt", "content");
    when(myFileRepository.findById("test.txt")).thenReturn(Optional.of(myFile));

    MyFile result = myFileService.getFile("test.txt");

    assertThat(result).isEqualTo(myFile);
  }

  @Test
  void testGetFileWhenFileDoesNotExist() {
    when(myFileRepository.findById("test.txt")).thenReturn(Optional.empty());

    assertThatThrownBy(() -> myFileService.getFile("test.txt"))
        .isInstanceOf(MyFileNotFoundException.class)
        .hasMessage("File with name 'test.txt' not found");
  }

  @Test
  void testSaveFile() {
    MyFile myFile = new MyFile("test.txt", "content");
    when(myFileRepository.save(myFile)).thenReturn(myFile);

    MyFile result = myFileService.saveFile(myFile);

    assertThat(result).isEqualTo(myFile);
    verify(myFileRepository).save(myFile);
  }
}
