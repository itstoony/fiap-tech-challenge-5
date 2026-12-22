package br.com.fiapx.video.application;

public class VideoNaoEncontradoException extends RuntimeException {
    public VideoNaoEncontradoException(String message) {
        super(message);
    }
}
