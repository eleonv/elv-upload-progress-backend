package com.example.upload;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/api/files")
public class UploadController {

    private final Path root = Paths.get("uploads");

    public UploadController() throws Exception {
        Files.createDirectories(root);
    }

    public record UploadResponse(String storedName, String originalName, long size, String contentType) {}

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UploadResponse> upload(@RequestParam("file") MultipartFile file) throws Exception {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        // (Opcional) Validación de tipos
        // if (!Objects.requireNonNullElse(file.getContentType(), "").startsWith("image/")) return ResponseEntity.status(415).build();

        String original = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        String stored = UUID.randomUUID() + "_" + original;
        Path dest = root.resolve(stored);

        try (InputStream in = file.getInputStream()) {
            Files.copy(in, dest, StandardCopyOption.REPLACE_EXISTING);
        }

        return ResponseEntity.ok(new UploadResponse(stored, original, file.getSize(), file.getContentType()));
    }

    @GetMapping(value = "/test")
    public ResponseEntity<?> test() throws Exception {
        return ResponseEntity.ok(Map.of("message", "prueba Get"));
    }

}
