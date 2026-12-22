package br.com.fiapx.video.adapter.in.web;

import org.springframework.web.multipart.MultipartFile;

public class VideoRequest {
    private MultipartFile arquivo;

    public VideoRequest() {}

    public VideoRequest(MultipartFile arquivo) {
        this.arquivo = arquivo;
    }

    public MultipartFile getArquivo() { return arquivo; }
    public void setArquivo(MultipartFile arquivo) { this.arquivo = arquivo; }
}
