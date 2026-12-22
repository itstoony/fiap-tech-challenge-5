package br.com.fiapx.video.adapter.in.web;

import br.com.fiapx.video.application.UploadVideoUseCase;
import br.com.fiapx.video.application.ListarVideosUseCase;
import br.com.fiapx.video.application.ConsultarVideoUseCase;
import br.com.fiapx.video.domain.Video;
import br.com.fiapx.video.domain.Status;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    private final UploadVideoUseCase uploadVideoUseCase;
    private final ListarVideosUseCase listarVideosUseCase;
    private final ConsultarVideoUseCase consultarVideoUseCase;
    private final String pastaUpload;

    public VideoController(
        UploadVideoUseCase uploadVideoUseCase,
        ListarVideosUseCase listarVideosUseCase,
        ConsultarVideoUseCase consultarVideoUseCase
    ) {
        this.uploadVideoUseCase = uploadVideoUseCase;
        this.listarVideosUseCase = listarVideosUseCase;
        this.consultarVideoUseCase = consultarVideoUseCase;
        this.pastaUpload = System.getenv().getOrDefault("UPLOAD_DIR", "/tmp/uploads");
    }

    @PostMapping
    public ResponseEntity<VideoResponse> upload(
        @RequestParam("arquivo") MultipartFile arquivo,
        @RequestHeader("X-Usuario-Id") String usuarioId
    ) throws Exception {
        Files.createDirectories(Paths.get(pastaUpload));
        String nomeArquivo = arquivo.getOriginalFilename();
        Path caminhoArquivo = Paths.get(pastaUpload, usuarioId, System.nanoTime() + "_" + nomeArquivo);
        Files.createDirectories(caminhoArquivo.getParent());
        arquivo.transferTo(caminhoArquivo);

        Video video = uploadVideoUseCase.executar(usuarioId, nomeArquivo, caminhoArquivo.toString());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(new VideoResponse(video));
    }

    @GetMapping
    public ResponseEntity<List<VideoResponse>> listar(
        @RequestHeader("X-Usuario-Id") String usuarioId
    ) {
        List<Video> videos = listarVideosUseCase.executar(usuarioId);
        List<VideoResponse> responses = videos.stream()
            .map(VideoResponse::new)
            .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoResponse> consultar(
        @PathVariable String id,
        @RequestHeader("X-Usuario-Id") String usuarioId
    ) {
        Video video = consultarVideoUseCase.executar(id);
        if (!video.getUsuarioId().equals(usuarioId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.ok(new VideoResponse(video));
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(
        @PathVariable String id,
        @RequestHeader("X-Usuario-Id") String usuarioId
    ) throws Exception {
        Video video = consultarVideoUseCase.executar(id);

        if (!video.getUsuarioId().equals(usuarioId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        if (video.getStatus() != Status.CONCLUIDO) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Path caminhoZip = Paths.get(pastaUpload, id, id + ".zip");
        if (!Files.exists(caminhoZip)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Resource resource = new FileSystemResource(caminhoZip);
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + id + ".zip\"")
            .header(HttpHeaders.CONTENT_TYPE, "application/zip")
            .body(resource);
    }
}
