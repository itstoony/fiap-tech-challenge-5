package br.com.fiapx.video.adapter.out.persistence;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "outbox")
public class OutboxEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "video_id", nullable = false)
    private String videoId;

    @Column(nullable = false)
    private String evento;

    @Column(columnDefinition = "JSONB", nullable = false)
    private String payload;

    @Column(nullable = false)
    private Boolean publicado = false;

    @Column(nullable = false)
    private LocalDateTime dataCriacao = LocalDateTime.now();

    @Column
    private LocalDateTime dataPublicacao;

    public OutboxEntity() {}

    public OutboxEntity(String videoId, String evento, String payload) {
        this.videoId = videoId;
        this.evento = evento;
        this.payload = payload;
    }

    public void marcarPublicado() {
        this.publicado = true;
        this.dataPublicacao = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getVideoId() { return videoId; }
    public String getEvento() { return evento; }
    public String getPayload() { return payload; }
    public Boolean getPublicado() { return publicado; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getDataPublicacao() { return dataPublicacao; }
}
