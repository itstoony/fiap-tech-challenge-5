package br.com.fiapx.video.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OutboxJpaRepository extends JpaRepository<OutboxEntity, Long> {
    List<OutboxEntity> findByPublicadoFalse();
    List<OutboxEntity> findByVideoId(String videoId);
}
