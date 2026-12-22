package br.com.fiapx.video.application;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;
import br.com.fiapx.video.domain.EventoPublicador;
import java.util.UUID;

public class UploadVideoUseCase {
    private final VideoRepository repository;
    private final EventoPublicador publicador;

    public UploadVideoUseCase(VideoRepository repository, EventoPublicador publicador) {
        this.repository = repository;
        this.publicador = publicador;
    }

    public Video executar(String usuarioId, String nomeArquivo, String caminhoArquivo) {
        String videoId = UUID.randomUUID().toString();
        Video video = new Video(videoId, usuarioId, nomeArquivo, caminhoArquivo);

        repository.salvar(video);
        publicador.publicarVideoRecebido(videoId, usuarioId, caminhoArquivo);

        return video;
    }
}
