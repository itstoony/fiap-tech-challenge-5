package br.com.fiapx.video.adapter.out.messaging;

import br.com.fiapx.video.domain.OutboxRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import java.util.Map;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class EventoPublicadorRabbitMQTest {
    private EventoPublicadorRabbitMQ publicador;
    @Mock private RabbitTemplate rabbitTemplate;
    @Mock private OutboxRepository outboxRepository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        publicador = new EventoPublicadorRabbitMQ(rabbitTemplate, outboxRepository);
    }

    @Test
    void devePublicarVideoRecebidoNoOutbox() {
        String videoId = "video123";
        String usuarioId = "user123";
        String caminhoArquivo = "/uploads/video.mp4";

        publicador.publicarVideoRecebido(videoId, usuarioId, caminhoArquivo);

        verify(outboxRepository).salvar(eq(videoId), eq("video.recebido"), anyString());
    }

    @Test
    void devePublicarEventosPendentes() {
        String payload = "{\"videoId\":\"video123\",\"usuarioId\":\"user123\",\"caminhoArquivo\":\"/uploads/video.mp4\"}";
        when(outboxRepository.listarNaoPublicados()).thenReturn(java.util.Arrays.asList(payload));

        publicador.publicarEventosPendentes();

        ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
        verify(rabbitTemplate, times(1)).convertAndSend(anyString(), anyString(), captor.capture());
        assertTrue(captor.getValue() instanceof Map);
        verify(outboxRepository).marcarPublicado("video123", "video.recebido");
    }
}
