package br.com.fiapx.video.adapter.out.messaging;

import br.com.fiapx.video.domain.EventoPublicador;
import br.com.fiapx.video.domain.OutboxRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;

@Component
public class EventoPublicadorRabbitMQ implements EventoPublicador {
    private final RabbitTemplate rabbitTemplate;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper mapper;

    public EventoPublicadorRabbitMQ(RabbitTemplate rabbitTemplate, OutboxRepository outboxRepository) {
        this.rabbitTemplate = rabbitTemplate;
        this.outboxRepository = outboxRepository;
        this.mapper = new ObjectMapper();
    }

    @Override
    public void publicarVideoRecebido(String videoId, String usuarioId, String caminhoArquivo) {
        Map<String, Object> evento = new HashMap<>();
        evento.put("videoId", videoId);
        evento.put("usuarioId", usuarioId);
        evento.put("caminhoArquivo", caminhoArquivo);

        try {
            String payload = mapper.writeValueAsString(evento);
            outboxRepository.salvar(videoId, "video.recebido", payload);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao serializar evento", e);
        }
    }

    public void publicarEventosPendentes() {
        try {
            outboxRepository.listarNaoPublicados().forEach(payload -> {
                try {
                    Map<String, Object> evento = mapper.readValue(payload, Map.class);
                    String videoId = (String) evento.get("videoId");
                    rabbitTemplate.convertAndSend("fiapx.events", "video.recebido", evento);
                    outboxRepository.marcarPublicado(videoId, "video.recebido");
                } catch (Exception e) {
                    System.err.println("Erro ao publicar evento pendente: " + e.getMessage());
                }
            });
        } catch (Exception e) {
            System.err.println("Erro ao listar eventos pendentes: " + e.getMessage());
        }
    }
}
