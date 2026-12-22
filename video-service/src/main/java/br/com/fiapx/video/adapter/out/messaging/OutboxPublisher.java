package br.com.fiapx.video.adapter.out.messaging;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OutboxPublisher {
    private final EventoPublicadorRabbitMQ publicador;

    public OutboxPublisher(EventoPublicadorRabbitMQ publicador) {
        this.publicador = publicador;
    }

    @Scheduled(fixedDelay = 5000) // Publica a cada 5 segundos
    public void publicarPendentes() {
        try {
            publicador.publicarEventosPendentes();
        } catch (Exception e) {
            System.err.println("Erro ao publicar eventos pendentes: " + e.getMessage());
        }
    }
}
