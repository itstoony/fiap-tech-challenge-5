package br.com.fiapx.processor.domain;

import java.nio.file.Path;

public class ProcessadorVideo {
    private String videoId;
    private String usuarioId;
    private String caminhoArquivo;

    public ProcessadorVideo(String videoId, String usuarioId, String caminhoArquivo) {
        this.videoId = videoId;
        this.usuarioId = usuarioId;
        this.caminhoArquivo = caminhoArquivo;
    }

    public void validar() {
        if (videoId == null || videoId.isBlank()) {
            throw new IllegalArgumentException("videoId obrigatório");
        }
        if (caminhoArquivo == null || caminhoArquivo.isBlank()) {
            throw new IllegalArgumentException("caminhoArquivo obrigatório");
        }
    }

    public String getVideoId() { return videoId; }
    public String getUsuarioId() { return usuarioId; }
    public String getCaminhoArquivo() { return caminhoArquivo; }
}
