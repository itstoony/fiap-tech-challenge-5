package br.com.fiapx.video.adapter.out.messaging;

import br.com.fiapx.video.domain.EventoPublicador;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;

@Component
public class EventoPublicadorRabbitMQ implements EventoPublicador {
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper mapper;

    public EventoPublicadorRabbitMQ(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
        this.mapper = new ObjectMapper();
    }

    @Override
    public void publicarVideoRecebido(String videoId, String usuarioId, String caminhoArquivo) {
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", videoId);
        evento.put("usuarioId", usuarioId);
        evento.put("caminhoArquivo", caminhoArquivo);

        rabbitTemplate.convertAndSend("fiapx.events", "video.recebido", evento);
    }
}
