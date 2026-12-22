package br.com.fiapx.processor.domain;

public interface ExtratorFrames {
    String extrair(String caminhoVideo, String videoId) throws Exception;
}
