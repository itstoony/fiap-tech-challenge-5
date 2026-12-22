package br.com.fiapx.video.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Main Exchange
    @Bean
    public TopicExchange fiapxEventsExchange() {
        return new TopicExchange("fiapx.events", true, false);
    }

    // Video Recebido - Main Queue
    @Bean
    public Queue videoRecebidoQueue() {
        return QueueBuilder.durable("video.recebido.queue")
            .withArgument("x-dead-letter-exchange", "video.recebido.dlx")
            .withArgument("x-message-ttl", 86400000) // 24h
            .build();
    }

    // Video Recebido - DLQ
    @Bean
    public Queue videoRecebidoDlq() {
        return QueueBuilder.durable("video.recebido.dlq").build();
    }

    @Bean
    public DirectExchange videoRecebidoDlxExchange() {
        return new DirectExchange("video.recebido.dlx", true, false);
    }

    @Bean
    public Binding videoRecebidoBinding() {
        return BindingBuilder.bind(videoRecebidoQueue())
            .to(fiapxEventsExchange())
            .with("video.recebido");
    }

    @Bean
    public Binding videoRecebidoDlxBinding() {
        return BindingBuilder.bind(videoRecebidoDlq())
            .to(videoRecebidoDlxExchange())
            .with("video.recebido.dlq");
    }

    // Video Processado Queue
    @Bean
    public Queue videoProcessadoQueue() {
        return QueueBuilder.durable("video.processado.queue")
            .withArgument("x-dead-letter-exchange", "video.processado.dlx")
            .build();
    }

    @Bean
    public Queue videoProcessadoDlq() {
        return QueueBuilder.durable("video.processado.dlq").build();
    }

    @Bean
    public DirectExchange videoProcessadoDlxExchange() {
        return new DirectExchange("video.processado.dlx", true, false);
    }

    @Bean
    public Binding videoProcessadoBinding() {
        return BindingBuilder.bind(videoProcessadoQueue())
            .to(fiapxEventsExchange())
            .with("video.processado");
    }

    @Bean
    public Binding videoProcessadoDlxBinding() {
        return BindingBuilder.bind(videoProcessadoDlq())
            .to(videoProcessadoDlxExchange())
            .with("video.processado.dlq");
    }

    // Video Falhou Queue
    @Bean
    public Queue videoFalhouQueue() {
        return QueueBuilder.durable("video.falhou.queue")
            .withArgument("x-dead-letter-exchange", "video.falhou.dlx")
            .build();
    }

    @Bean
    public Queue videoFalhouDlq() {
        return QueueBuilder.durable("video.falhou.dlq").build();
    }

    @Bean
    public DirectExchange videoFalhouDlxExchange() {
        return new DirectExchange("video.falhou.dlx", true, false);
    }

    @Bean
    public Binding videoFalhouBinding() {
        return BindingBuilder.bind(videoFalhouQueue())
            .to(fiapxEventsExchange())
            .with("video.falhou");
    }

    @Bean
    public Binding videoFalhouDlxBinding() {
        return BindingBuilder.bind(videoFalhouDlq())
            .to(videoFalhouDlxExchange())
            .with("video.falhou.dlq");
    }
}
