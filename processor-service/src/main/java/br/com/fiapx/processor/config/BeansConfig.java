package br.com.fiapx.processor.config;

import br.com.fiapx.processor.application.ProcessarVideoUseCase;
import br.com.fiapx.processor.domain.ExtratorFrames;
import br.com.fiapx.processor.domain.EventoPublicador;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {
    @Bean
    public ProcessarVideoUseCase processarVideoUseCase(ExtratorFrames extrator, EventoPublicador publicador) {
        return new ProcessarVideoUseCase(extrator, publicador);
    }
}
