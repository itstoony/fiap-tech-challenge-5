package br.com.fiapx.video.adapter.in.messaging;

import br.com.fiapx.video.domain.VideoRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class EventoConsumidor {
    private final VideoRepository videoRepository;

    public EventoConsumidor(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    @RabbitListener(queues = "video.processado.queue")
    public void consumirVideoProcessado(Map<String, Object> evento) {
        String videoId = (String) evento.get("videoId");
        videoRepository.encontrarPorId(videoId).ifPresent(video -> {
            video.marcarConcluido();
            videoRepository.salvar(video);
        });
    }

    @RabbitListener(queues = "video.falhou.queue")
    public void consumirVideoFalhou(Map<String, Object> evento) {
        String videoId = (String) evento.get("videoId");
        String mensagemErro = (String) evento.getOrDefault("mensagemErro", "Erro desconhecido");

        videoRepository.encontrarPorId(videoId).ifPresent(video -> {
            video.marcarErro(mensagemErro);
            videoRepository.salvar(video);
        });
    }
}
