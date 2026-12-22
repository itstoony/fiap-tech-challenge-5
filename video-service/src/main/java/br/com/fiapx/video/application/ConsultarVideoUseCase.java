package br.com.fiapx.video.application;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;

public class ConsultarVideoUseCase {
    private final VideoRepository repository;

    public ConsultarVideoUseCase(VideoRepository repository) {
        this.repository = repository;
    }

    public Video executar(String videoId) {
        return repository.encontrarPorId(videoId)
            .orElseThrow(() -> new VideoNaoEncontradoException("Video " + videoId + " não encontrado"));
    }
}
