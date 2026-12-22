package br.com.fiapx.video.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VideoJpaRepository extends JpaRepository<VideoEntity, String> {
    List<VideoEntity> findByUsuarioId(String usuarioId);
}
