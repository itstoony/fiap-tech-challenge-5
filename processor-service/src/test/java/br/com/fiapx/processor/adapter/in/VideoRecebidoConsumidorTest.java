package br.com.fiapx.processor.adapter.in;

import br.com.fiapx.processor.application.ProcessarVideoUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.HashMap;
import java.util.Map;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class VideoRecebidoConsumidorTest {
    private VideoRecebidoConsumidor consumidor;
    @Mock private ProcessarVideoUseCase processarVideoUseCase;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        consumidor = new VideoRecebidoConsumidor(processarVideoUseCase);
    }

    @Test
    void deveConsumiEventoVideoRecebido() {
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", "video123");
        evento.put("usuarioId", "user123");
        evento.put("caminhoArquivo", "/uploads/video.mp4");

        consumidor.consumir(evento);

        ArgumentCaptor<String> videoIdCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> usuarioIdCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> caminhoCaptor = ArgumentCaptor.forClass(String.class);

        verify(processarVideoUseCase).executar(videoIdCaptor.capture(), usuarioIdCaptor.capture(), caminhoCaptor.capture());

        assertEquals("video123", videoIdCaptor.getValue());
        assertEquals("user123", usuarioIdCaptor.getValue());
        assertEquals("/uploads/video.mp4", caminhoCaptor.getValue());
    }
}
