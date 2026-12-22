package br.com.fiapx.processor.adapter.out.messaging;

import br.com.fiapx.processor.domain.EventoPublicador;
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
    public void publicarVideoProcessado(String videoId, String usuarioId) {
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", videoId);
        evento.put("usuarioId", usuarioId);

        rabbitTemplate.convertAndSend("fiapx.events", "video.processado", evento);
    }

    @Override
    public void publicarVideoFalhou(String videoId, String usuarioId, String mensagemErro) {
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", videoId);
        evento.put("usuarioId", usuarioId);
        evento.put("mensagemErro", mensagemErro);

        rabbitTemplate.convertAndSend("fiapx.events", "video.falhou", evento);
    }
}
