package br.com.fiapx.video.adapter.in.messaging;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import static org.mockito.Mockito.*;

class EventoConsumidorTest {
    private EventoConsumidor consumidor;
    @Mock private VideoRepository videoRepository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        consumidor = new EventoConsumidor(videoRepository);
    }

    @Test
    void deveProcessarVideoProcessadoComSucesso() {
        String videoId = "video123";
        Video video = new Video(videoId, "user123", "video.mp4", "/path");
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", videoId);

        when(videoRepository.encontrarPorId(videoId)).thenReturn(Optional.of(video));

        consumidor.consumirVideoProcessado(evento);

        verify(videoRepository).encontrarPorId(videoId);
        verify(videoRepository).salvar(any(Video.class));
    }

    @Test
    void deveProcessarVideoFalhouComSucesso() {
        String videoId = "video456";
        Video video = new Video(videoId, "user456", "video.mp4", "/path");
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", videoId);
        evento.put("mensagemErro", "Codec não suportado");

        when(videoRepository.encontrarPorId(videoId)).thenReturn(Optional.of(video));

        consumidor.consumirVideoFalhou(evento);

        verify(videoRepository).encontrarPorId(videoId);
        verify(videoRepository).salvar(any(Video.class));
    }

    @Test
    void deveIgnorarEventoParaVideoInexistente() {
        String videoId = "videoInexistente";
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", videoId);

        when(videoRepository.encontrarPorId(videoId)).thenReturn(Optional.empty());

        consumidor.consumirVideoProcessado(evento);

        verify(videoRepository).encontrarPorId(videoId);
        verify(videoRepository, never()).salvar(any());
    }
}
