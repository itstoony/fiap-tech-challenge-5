package br.com.fiapx.video.adapter.in.web;

import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.Status;
import java.time.LocalDateTime;

public class VideoResponse {
    private String id;
    private String nomeArquivo;
    private Status status;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private String mensagemErro;

    public VideoResponse(Video video) {
        this.id = video.getId();
        this.nomeArquivo = video.getNomeArquivo();
        this.status = video.getStatus();
        this.dataCriacao = video.getDataCriacao();
        this.dataAtualizacao = video.getDataAtualizacao();
        this.mensagemErro = video.getMensagemErro();
    }

    public String getId() { return id; }
    public String getNomeArquivo() { return nomeArquivo; }
    public Status getStatus() { return status; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public String getMensagemErro() { return mensagemErro; }
}
