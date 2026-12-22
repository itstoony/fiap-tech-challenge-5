package br.com.fiapx.video.domain;

import java.util.List;
import java.util.Optional;

public interface VideoRepository {
    Video salvar(Video video);
    Optional<Video> encontrarPorId(String id);
    List<Video> listarPorUsuario(String usuarioId);
}
