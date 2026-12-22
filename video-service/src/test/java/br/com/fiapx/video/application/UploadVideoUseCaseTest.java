package br.com.fiapx.video.application;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;
import br.com.fiapx.video.domain.EventoPublicador;
import br.com.fiapx.video.domain.Status;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class UploadVideoUseCaseTest {
    private UploadVideoUseCase useCase;
    @Mock private VideoRepository repository;
    @Mock private EventoPublicador publicador;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        useCase = new UploadVideoUseCase(repository, publicador);
    }

    @Test
    void deveUploadarVideoComSucesso() {
        String usuarioId = "user123";
        String nomeArquivo = "video.mp4";
        String caminhoArquivo = "/uploads/video.mp4";

        when(repository.salvar(any(Video.class))).thenAnswer(inv -> inv.getArgument(0));

        Video resultado = useCase.executar(usuarioId, nomeArquivo, caminhoArquivo);

        assertNotNull(resultado.getId());
        assertEquals(usuarioId, resultado.getUsuarioId());
        assertEquals(nomeArquivo, resultado.getNomeArquivo());
        assertEquals(Status.RECEBIDO, resultado.getStatus());
        verify(repository).salvar(any(Video.class));
        verify(publicador).publicarVideoRecebido(anyString(), eq(usuarioId), eq(caminhoArquivo));
    }

    @Test
    void devePublicarEventoAoUpload() {
        String usuarioId = "user456";
        String nomeArquivo = "outro.mp4";
        String caminhoArquivo = "/uploads/outro.mp4";

        when(repository.salvar(any(Video.class))).thenAnswer(inv -> inv.getArgument(0));

        useCase.executar(usuarioId, nomeArquivo, caminhoArquivo);

        verify(publicador, times(1)).publicarVideoRecebido(anyString(), eq(usuarioId), eq(caminhoArquivo));
    }
}
