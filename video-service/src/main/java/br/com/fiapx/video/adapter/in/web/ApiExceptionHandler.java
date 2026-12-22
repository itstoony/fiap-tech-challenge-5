package br.com.fiapx.video.adapter.in.web;

import br.com.fiapx.video.application.VideoNaoEncontradoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(VideoNaoEncontradoException.class)
    public ResponseEntity<String> handleVideoNaoEncontrado(VideoNaoEncontradoException e) {
        return ResponseEntity.notFound().build();
    }
}
