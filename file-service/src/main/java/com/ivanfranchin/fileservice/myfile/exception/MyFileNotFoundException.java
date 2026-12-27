package com.ivanfranchin.fileservice.myfile.exception;

import java.io.IOException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MyFileNotFoundException extends IOException {

  public MyFileNotFoundException(String message) {
    super(message);
  }
}
