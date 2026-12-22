package br.com.fiapx.processor.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProcessadorVideoTest {
    @Test
    void deveValidarProcessadorVideo() {
        ProcessadorVideo video = new ProcessadorVideo("video123", "user123", "/uploads/video.mp4");
        assertDoesNotThrow(() -> video.validar());
    }

    @Test
    void deveLancarExcecaoComVideoIdVazio() {
        ProcessadorVideo video = new ProcessadorVideo("", "user123", "/uploads/video.mp4");
        assertThrows(IllegalArgumentException.class, () -> video.validar());
    }

    @Test
    void deveLancarExcecaoComCaminhoVazio() {
        ProcessadorVideo video = new ProcessadorVideo("video123", "user123", "");
        assertThrows(IllegalArgumentException.class, () -> video.validar());
    }
}
