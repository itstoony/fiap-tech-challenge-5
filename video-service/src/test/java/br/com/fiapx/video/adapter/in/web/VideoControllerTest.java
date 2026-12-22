package br.com.fiapx.video.adapter.in.web;

import br.com.fiapx.video.application.UploadVideoUseCase;
import br.com.fiapx.video.application.ListarVideosUseCase;
import br.com.fiapx.video.application.ConsultarVideoUseCase;
import br.com.fiapx.video.domain.Video;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class VideoControllerTest {
    private VideoController controller;
    @Mock private UploadVideoUseCase uploadVideoUseCase;
    @Mock private ListarVideosUseCase listarVideosUseCase;
    @Mock private ConsultarVideoUseCase consultarVideoUseCase;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        controller = new VideoController(uploadVideoUseCase, listarVideosUseCase, consultarVideoUseCase);
    }

    @Test
    void deveListarVideosComSucesso() {
        String usuarioId = "user123";
        Video video = new Video("id1", usuarioId, "video.mp4", "/path");

        when(listarVideosUseCase.executar(usuarioId)).thenReturn(Arrays.asList(video));

        var resultado = controller.listar(usuarioId);

        assertNotNull(resultado);
        assertEquals(1, resultado.getBody().size());
        verify(listarVideosUseCase).executar(usuarioId);
    }

    @Test
    void deveConsultarVideoComSucesso() {
        String usuarioId = "user123";
        String videoId = "id1";
        Video video = new Video(videoId, usuarioId, "video.mp4", "/path");

        when(consultarVideoUseCase.executar(videoId)).thenReturn(video);

        var resultado = controller.consultar(videoId, usuarioId);

        assertNotNull(resultado);
        assertEquals(videoId, resultado.getBody().getId());
        verify(consultarVideoUseCase).executar(videoId);
    }

    @Test
    void deveRetornarForbiddenParaOutroUsuario() {
        String usuarioId = "user123";
        String outraUsuario = "user456";
        String videoId = "id1";
        Video video = new Video(videoId, outraUsuario, "video.mp4", "/path");

        when(consultarVideoUseCase.executar(videoId)).thenReturn(video);

        var resultado = controller.consultar(videoId, usuarioId);

        assertEquals(403, resultado.getStatusCode().value());
    }

    @Test
    void deveRetornarNotFoundSeZipNaoExiste() throws Exception {
        String usuarioId = "user123";
        String videoId = "id1";
        Video video = new Video(videoId, usuarioId, "video.mp4", "/path");
        video.marcarConcluido();

        when(consultarVideoUseCase.executar(videoId)).thenReturn(video);

        var resultado = controller.download(videoId, usuarioId);

        assertEquals(404, resultado.getStatusCode().value());
    }

    @Test
    void deveRetornarBadRequestSeVideoPendente() throws Exception {
        String usuarioId = "user123";
        String videoId = "id2";
        Video video = new Video(videoId, usuarioId, "video.mp4", "/path");

        when(consultarVideoUseCase.executar(videoId)).thenReturn(video);

        var resultado = controller.download(videoId, usuarioId);

        assertEquals(400, resultado.getStatusCode().value());
    }
}
