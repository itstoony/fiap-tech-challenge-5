package br.com.fiapx.video.domain;

import java.time.LocalDateTime;

public class Video {
    private String id;
    private String usuarioId;
    private String nomeArquivo;
    private Status status;
    private String caminhoArquivo;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private String mensagemErro;

    public Video(String id, String usuarioId, String nomeArquivo, String caminhoArquivo) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.nomeArquivo = nomeArquivo;
        this.caminhoArquivo = caminhoArquivo;
        this.status = Status.RECEBIDO;
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void marcarProcessando() {
        this.status = Status.PROCESSANDO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void marcarConcluido() {
        this.status = Status.CONCLUIDO;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void marcarErro(String mensagem) {
        this.status = Status.ERRO;
        this.mensagemErro = mensagem;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getUsuarioId() { return usuarioId; }
    public String getNomeArquivo() { return nomeArquivo; }
    public Status getStatus() { return status; }
    public String getCaminhoArquivo() { return caminhoArquivo; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public String getMensagemErro() { return mensagemErro; }
}
