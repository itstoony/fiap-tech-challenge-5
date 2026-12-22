package br.com.fiapx.video.adapter.out.persistence;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.VideoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class VideoRepositoryAdapter implements VideoRepository {
    private final VideoJpaRepository jpaRepository;

    public VideoRepositoryAdapter(VideoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Video salvar(Video video) {
        VideoEntity entity = new VideoEntity(video);
        jpaRepository.save(entity);
        return entity.toDomain();
    }

    @Override
    public Optional<Video> encontrarPorId(String id) {
        return jpaRepository.findById(id).map(VideoEntity::toDomain);
    }

    @Override
    public List<Video> listarPorUsuario(String usuarioId) {
        return jpaRepository.findByUsuarioId(usuarioId).stream()
            .map(VideoEntity::toDomain)
            .collect(Collectors.toList());
    }
}
