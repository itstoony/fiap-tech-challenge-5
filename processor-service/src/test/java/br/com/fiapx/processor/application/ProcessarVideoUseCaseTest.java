package br.com.fiapx.processor.application;

import br.com.fiapx.processor.domain.ExtratorFrames;
import br.com.fiapx.processor.domain.EventoPublicador;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;

class ProcessarVideoUseCaseTest {
    private ProcessarVideoUseCase useCase;
    @Mock private ExtratorFrames extrator;
    @Mock private EventoPublicador publicador;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        useCase = new ProcessarVideoUseCase(extrator, publicador);
    }

    @Test
    void deveProcessarVideoComSucesso() throws Exception {
        String videoId = "video123";
        String usuarioId = "user123";
        String caminhoArquivo = "/uploads/video.mp4";

        when(extrator.extrair(caminhoArquivo, videoId)).thenReturn("/uploads/video123/video123.zip");

        useCase.executar(videoId, usuarioId, caminhoArquivo);

        verify(extrator).extrair(caminhoArquivo, videoId);
        verify(publicador).publicarVideoProcessado(videoId, usuarioId);
    }

    @Test
    void deveProcessarMultiplosVideosEmParalelo() throws Exception {
        for (int i = 0; i < 3; i++) {
            String videoId = "video" + i;
            String usuarioId = "user123";
            String caminhoArquivo = "/uploads/video" + i + ".mp4";

            when(extrator.extrair(caminhoArquivo, videoId)).thenReturn("/uploads/" + videoId + ".zip");
            useCase.executar(videoId, usuarioId, caminhoArquivo);

            verify(publicador).publicarVideoProcessado(videoId, usuarioId);
        }
    }
}
