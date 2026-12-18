package uz.pdp.teacher.service;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.teacher.exception.InvalidFileException;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;
import java.util.UUID;

@Service
public class FileStorageService {

    private static final Set<String> PHOTO_EXT = Set.of(".png", ".jpg", ".jpeg", ".webp", ".gif");
    private static final Set<String> CV_EXT = Set.of(".pdf");

    private final Path root = Paths.get("learning-center-uploads", "teacher").toAbsolutePath().normalize();

    public FileStorageService() {
        try {
            Files.createDirectories(root);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public String savePhoto(MultipartFile file) {
        return save(file, PHOTO_EXT, "image/", null, "Rasm faqat png, jpg, jpeg, webp yoki gif bo'lishi kerak");
    }

    public String saveCv(MultipartFile file) {
        return save(file, CV_EXT, "application/pdf", "cv", "Rezyume faqat PDF bo'lishi kerak");
    }

    private String save(MultipartFile file, Set<String> allowedExt, String contentType,
                        String suffix, String errorMessage) {
        if (file == null || file.isEmpty()) return null;

        String original = file.getOriginalFilename() == null ? "" : file.getOriginalFilename();
        int dot = original.lastIndexOf('.');
        String ext = dot >= 0 ? original.substring(dot).toLowerCase() : "";
        String type = file.getContentType() == null ? "" : file.getContentType();

        if (!allowedExt.contains(ext) || !type.startsWith(contentType)) {
            throw new InvalidFileException(errorMessage);
        }

        String name = UUID.randomUUID() + (suffix == null ? "" : "-" + suffix) + ext;
        try {
            file.transferTo(root.resolve(name));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return name;
    }

    public Resource load(String filename) {
        Path file = root.resolve(filename).normalize();
        if (!file.startsWith(root) || !Files.isRegularFile(file)) return null;
        return new FileSystemResource(file);
    }

    public void delete(String filename) {
        if (filename == null) return;
        try {
            Path file = root.resolve(filename).normalize();
            if (file.startsWith(root)) Files.deleteIfExists(file);
        } catch (IOException ignored) {
        }
    }
}
