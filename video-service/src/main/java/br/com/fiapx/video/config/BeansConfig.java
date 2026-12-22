package br.com.fiapx.video.config;

import br.com.fiapx.video.application.UploadVideoUseCase;
import br.com.fiapx.video.application.ListarVideosUseCase;
import br.com.fiapx.video.application.ConsultarVideoUseCase;
import br.com.fiapx.video.domain.VideoRepository;
import br.com.fiapx.video.domain.EventoPublicador;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {
    @Bean
    public UploadVideoUseCase uploadVideoUseCase(VideoRepository repository, EventoPublicador publicador) {
        return new UploadVideoUseCase(repository, publicador);
    }

    @Bean
    public ListarVideosUseCase listarVideosUseCase(VideoRepository repository) {
        return new ListarVideosUseCase(repository);
    }

    @Bean
    public ConsultarVideoUseCase consultarVideoUseCase(VideoRepository repository) {
        return new ConsultarVideoUseCase(repository);
    }
}
