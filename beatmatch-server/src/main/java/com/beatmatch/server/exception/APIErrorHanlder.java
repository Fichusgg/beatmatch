package com.beatmatch.server.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.beatmatch.server.classes.ErrorResponse;

@RestControllerAdvice                                  // "this class handles errors for all controllers"
public class APIErrorHanlder {

    @ExceptionHandler(InvalidSessionException.class)         // "run this when InvalidSessionException is thrown"
    public ResponseEntity<ErrorResponse> handleInvalid(InvalidSessionException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)          // the status code to send 400
                .body(new ErrorResponse(e.getMessage()));  // the JSON body to send
    }
}