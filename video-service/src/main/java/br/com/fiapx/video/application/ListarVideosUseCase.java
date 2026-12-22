package br.com.fiapx.video.application;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;
import java.util.List;

public class ListarVideosUseCase {
    private final VideoRepository repository;

    public ListarVideosUseCase(VideoRepository repository) {
        this.repository = repository;
    }

    public List<Video> executar(String usuarioId) {
        return repository.listarPorUsuario(usuarioId);
    }
}
