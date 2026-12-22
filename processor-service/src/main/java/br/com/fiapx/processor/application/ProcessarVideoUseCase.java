package br.com.fiapx.processor.application;

import br.com.fiapx.processor.domain.ProcessadorVideo;
import br.com.fiapx.processor.domain.ExtratorFrames;
import br.com.fiapx.processor.domain.EventoPublicador;

public class ProcessarVideoUseCase {
    private final ExtratorFrames extrator;
    private final EventoPublicador publicador;

    public ProcessarVideoUseCase(ExtratorFrames extrator, EventoPublicador publicador) {
        this.extrator = extrator;
        this.publicador = publicador;
    }

    public void executar(String videoId, String usuarioId, String caminhoArquivo) {
        ProcessadorVideo video = new ProcessadorVideo(videoId, usuarioId, caminhoArquivo);
        video.validar();

        try {
            String caminhoZip = extrator.extrair(caminhoArquivo, videoId);
            publicador.publicarVideoProcessado(videoId, usuarioId);
        } catch (Exception e) {
            publicador.publicarVideoFalhou(videoId, usuarioId, e.getMessage());
        }
    }
}
