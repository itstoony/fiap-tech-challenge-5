package br.com.fiapx.processor.config;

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

    // Video Recebido Queue
    @Bean
    public Queue videoRecebidoQueue() {
        return QueueBuilder.durable("video.recebido.queue")
            .withArgument("x-dead-letter-exchange", "video.recebido.dlx")
            .build();
    }

    @Bean
    public Binding videoRecebidoBinding() {
        return BindingBuilder.bind(videoRecebidoQueue())
            .to(fiapxEventsExchange())
            .with("video.recebido");
    }

    // Video Recebido DLQ
    @Bean
    public Queue videoRecebidoDlq() {
        return QueueBuilder.durable("video.recebido.dlq").build();
    }

    @Bean
    public DirectExchange videoRecebidoDlxExchange() {
        return new DirectExchange("video.recebido.dlx", true, false);
    }

    @Bean
    public Binding videoRecebidoDlxBinding() {
        return BindingBuilder.bind(videoRecebidoDlq())
            .to(videoRecebidoDlxExchange())
            .with("video.recebido.dlq");
    }
}
