package br.com.fiapx.processor.adapter.in;

import br.com.fiapx.processor.application.ProcessarVideoUseCase;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class VideoRecebidoConsumidor {
    private final ProcessarVideoUseCase processarVideoUseCase;

    public VideoRecebidoConsumidor(ProcessarVideoUseCase processarVideoUseCase) {
        this.processarVideoUseCase = processarVideoUseCase;
    }

    @RabbitListener(queues = "video.recebido.queue", concurrency = "4")
    public void consumir(Map<String, Object> evento) {
        String videoId = (String) evento.get("videoId");
        String usuarioId = (String) evento.get("usuarioId");
        String caminhoArquivo = (String) evento.get("caminhoArquivo");

        processarVideoUseCase.executar(videoId, usuarioId, caminhoArquivo);
    }
}
