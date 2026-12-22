package br.com.fiapx.processor.domain;

public interface EventoPublicador {
    void publicarVideoProcessado(String videoId, String usuarioId);
    void publicarVideoFalhou(String videoId, String usuarioId, String mensagemErro);
}
