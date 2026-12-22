package br.com.fiapx.video.adapter.out.persistence;

import br.com.fiapx.video.domain.OutboxRepository;
import org.springframework.stereotype.Repository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class OutboxRepositoryAdapter implements OutboxRepository {
    private final OutboxJpaRepository jpaRepository;
    private final ObjectMapper mapper;

    public OutboxRepositoryAdapter(OutboxJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
        this.mapper = new ObjectMapper();
    }

    @Override
    public void salvar(String videoId, String evento, String payload) {
        OutboxEntity entity = new OutboxEntity(videoId, evento, payload);
        jpaRepository.save(entity);
    }

    @Override
    public List<String> listarNaoPublicados() {
        return jpaRepository.findByPublicadoFalse().stream()
            .map(OutboxEntity::getPayload)
            .collect(Collectors.toList());
    }

    @Override
    public void marcarPublicado(String videoId, String evento) {
        List<OutboxEntity> entities = jpaRepository.findByVideoId(videoId).stream()
            .filter(e -> e.getEvento().equals(evento) && !e.getPublicado())
            .collect(Collectors.toList());

        entities.forEach(OutboxEntity::marcarPublicado);
        jpaRepository.saveAll(entities);
    }
}
