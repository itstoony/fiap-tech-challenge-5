package br.com.fiapx.video.application;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ListarVideosUseCaseTest {
    private ListarVideosUseCase useCase;
    @Mock private VideoRepository repository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        useCase = new ListarVideosUseCase(repository);
    }

    @Test
    void deveListarVideosDoUsuario() {
        String usuarioId = "user123";
        Video video1 = new Video("id1", usuarioId, "video1.mp4", "/path1");
        Video video2 = new Video("id2", usuarioId, "video2.mp4", "/path2");

        when(repository.listarPorUsuario(usuarioId)).thenReturn(Arrays.asList(video1, video2));

        List<Video> resultado = useCase.executar(usuarioId);

        assertEquals(2, resultado.size());
        verify(repository).listarPorUsuario(usuarioId);
    }

    @Test
    void deveRetornarListaVaziaQuandoUsuarioNaoTemVideos() {
        String usuarioId = "user456";

        when(repository.listarPorUsuario(usuarioId)).thenReturn(Arrays.asList());

        List<Video> resultado = useCase.executar(usuarioId);

        assertEquals(0, resultado.size());
        verify(repository).listarPorUsuario(usuarioId);
    }
}
