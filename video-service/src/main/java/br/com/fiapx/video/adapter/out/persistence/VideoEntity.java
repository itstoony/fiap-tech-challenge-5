package br.com.fiapx.video.adapter.out.persistence;

import br.com.fiapx.video.domain.Status;
import br.com.fiapx.video.domain.Video;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "videos")
public class VideoEntity {
    @Id
    private String id;
    private String usuarioId;
    private String nomeArquivo;
    @Enumerated(EnumType.STRING)
    private Status status;
    private String caminhoArquivo;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private String mensagemErro;

    public VideoEntity() {}

    public VideoEntity(Video video) {
        this.id = video.getId();
        this.usuarioId = video.getUsuarioId();
        this.nomeArquivo = video.getNomeArquivo();
        this.status = video.getStatus();
        this.caminhoArquivo = video.getCaminhoArquivo();
        this.dataCriacao = video.getDataCriacao();
        this.dataAtualizacao = video.getDataAtualizacao();
        this.mensagemErro = video.getMensagemErro();
    }

    public Video toDomain() {
        Video video = new Video(id, usuarioId, nomeArquivo, caminhoArquivo);
        return video;
    }

    public String getId() { return id; }
    public String getUsuarioId() { return usuarioId; }
    public String getNomeArquivo() { return nomeArquivo; }
    public Status getStatus() { return status; }
    public String getCaminhoArquivo() { return caminhoArquivo; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public String getMensagemErro() { return mensagemErro; }

    public void setStatus(Status status) { this.status = status; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
    public void setMensagemErro(String mensagemErro) { this.mensagemErro = mensagemErro; }
}
