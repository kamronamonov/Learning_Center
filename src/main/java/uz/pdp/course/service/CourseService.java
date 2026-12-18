package uz.pdp.course.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.course.exception.CourseNotFoundException;
import uz.pdp.course.model.Course;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private static final String UPLOAD_DIR = "learning-center-uploads/course";
    private final List<Course> courses = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public CourseService() {
        // Test kurslar
        courses.add(new Course(idGenerator.getAndIncrement(), "Java Backend", "INTERMEDIATE", 2000000.0, 10, "java.png"));
        courses.add(new Course(idGenerator.getAndIncrement(), "Frontend React", "BEGINNER", 1500000.0, 4, "react.png"));
        courses.add(new Course(idGenerator.getAndIncrement(), "Spring Microservices", "ADVANCED", 2500000.0, 6, "spring.png"));
    }

    public List<Course> findFiltered(String search, Double maxPrice) {
        return courses.stream()

                .filter(c -> search == null || search.isBlank() ||
                        c.getName().toLowerCase().contains(search.trim().toLowerCase()))

                .filter(c -> maxPrice == null || c.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    //kursni id boyicha topish topilmasa notFoundException ga otadi
    public Course findById(Integer id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException("Kurs topilmadi: ID = " + id));
    }

    public Course save(Course course, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            Files.createDirectories(uploadPath);

            String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
            Files.copy(imageFile.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

            course.setImage(fileName);
        }
        course.setId(idGenerator.getAndIncrement());
        courses.add(course);
        return course;
    }
}