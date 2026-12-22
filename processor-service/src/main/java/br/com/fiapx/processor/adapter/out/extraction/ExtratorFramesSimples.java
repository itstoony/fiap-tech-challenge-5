package br.com.fiapx.processor.adapter.out.extraction;

import br.com.fiapx.processor.domain.ExtratorFrames;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Component
public class ExtratorFramesSimples implements ExtratorFrames {
    @Value("${UPLOAD_DIR:/tmp/uploads}")
    private String uploadDir;

    @Override
    public String extrair(String caminhoVideo, String videoId) throws Exception {
        Path videoPath = Paths.get(caminhoVideo);

        if (!Files.exists(videoPath)) {
            throw new FileNotFoundException("Vídeo não encontrado: " + caminhoVideo);
        }

        // Cria diretório de frames
        Path framesDir = Paths.get(uploadDir, videoId, "frames");
        Files.createDirectories(framesDir);

        // Simula extração: cria 5 frames de teste
        for (int i = 1; i <= 5; i++) {
            String frameFileName = "frame_" + String.format("%03d", i) + ".png";
            Path framePath = framesDir.resolve(frameFileName);
            Files.write(framePath, gerarFrameFake(i).getBytes());
        }

        // Cria ZIP
        String caminhoZip = Paths.get(uploadDir, videoId, videoId + ".zip").toString();
        criarZip(framesDir, caminhoZip);

        return caminhoZip;
    }

    private void criarZip(Path framesDir, String caminhoZip) throws IOException {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(caminhoZip))) {
            Files.list(framesDir)
                .forEach(framePath -> {
                    try {
                        ZipEntry entry = new ZipEntry(framePath.getFileName().toString());
                        zos.putNextEntry(entry);
                        zos.write(Files.readAllBytes(framePath));
                        zos.closeEntry();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
        }
    }

    private String gerarFrameFake(int numero) {
        return "Frame simulado número " + numero;
    }
}
