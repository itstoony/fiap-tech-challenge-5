package br.com.fiapx.video.domain;

import java.util.List;

public interface OutboxRepository {
    void salvar(String videoId, String evento, String payload);
    List<String> listarNaoPublicados();
    void marcarPublicado(String videoId, String evento);
}
