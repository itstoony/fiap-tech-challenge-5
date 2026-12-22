package br.com.fiapx.video.application;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ConsultarVideoUseCaseTest {
    private ConsultarVideoUseCase useCase;
    @Mock private VideoRepository repository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        useCase = new ConsultarVideoUseCase(repository);
    }

    @Test
    void deveConsultarVideoComSucesso() {
        String videoId = "id123";
        Video video = new Video(videoId, "user123", "video.mp4", "/path");

        when(repository.encontrarPorId(videoId)).thenReturn(Optional.of(video));

        Video resultado = useCase.executar(videoId);

        assertNotNull(resultado);
        assertEquals(videoId, resultado.getId());
    }

    @Test
    void deveLancarExcecaoQuandoVideoNaoEncontrado() {
        String videoId = "idInexistente";

        when(repository.encontrarPorId(videoId)).thenReturn(Optional.empty());

        assertThrows(VideoNaoEncontradoException.class, () -> useCase.executar(videoId));
    }
}
