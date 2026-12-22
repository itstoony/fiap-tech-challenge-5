package br.com.fiapx.video.domain;

public interface EventoPublicador {
    void publicarVideoRecebido(String videoId, String usuarioId, String caminhoArquivo);
}
