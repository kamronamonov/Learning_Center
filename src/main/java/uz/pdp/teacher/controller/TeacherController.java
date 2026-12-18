package uz.pdp.teacher.controller;

import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.teacher.service.FileStorageService;
import uz.pdp.teacher.exception.InvalidFileException;
import uz.pdp.teacher.entity.Teacher;
import uz.pdp.teacher.service.TeacherService;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;
    private final FileStorageService storage;

    public TeacherController(TeacherService teacherService, FileStorageService storage) {
        this.teacherService = teacherService;
        this.storage = storage;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("teachers", teacherService.findAll());
        return "teacher/list";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("teacher", teacherService.findById(id));
        return "teacher/view";
    }

    @GetMapping("/add")
    public String addPage() {
        return "teacher/add";
    }


    @ResponseBody
    @PostMapping("/save")
    public String saveTeacher(@ModelAttribute Teacher teacher) {
        teacherService.save(teacher);
        return "save";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id) {
        teacherService.delete(id);
        return "redirect:/teachers";
    }
    @PostMapping("/add")
    public String add(@RequestParam String fullName,
                      @RequestParam String subject,
                      @RequestParam Integer experience,
                      @RequestParam(value = "file", required = false) MultipartFile file,
                      @RequestParam(value = "cvFile", required = false) MultipartFile cvFile) {

        String photo = storage.savePhoto(file);
        String cv;
        try {
            cv = storage.saveCv(cvFile);
        } catch (InvalidFileException e) {
            storage.delete(photo);   // rasm saqlanib, CV xato bo'lsa, rasm yetim qolmasin
            throw e;
        }

        teacherService.save(Teacher.builder()
                .fullName(fullName)
                .subject(subject)
                .experience(experience)
                .photo(photo)
                .cv(cv)
                .build());
        return "redirect:/teachers";
    }
    @GetMapping("/photo/{filename:.+}")
    public ResponseEntity<Resource> photo(@PathVariable String filename) {
        Resource resource = storage.load(filename);
        if (resource == null) return ResponseEntity.notFound().build();
        MediaType type = MediaTypeFactory.getMediaType(resource).orElse(MediaType.APPLICATION_OCTET_STREAM);
        return ResponseEntity.ok().contentType(type).body(resource);
    }

    @GetMapping("/cv/{filename:.+}")
    public ResponseEntity<Resource> downloadCv(@PathVariable String filename) {
        Resource resource = storage.load(filename);
        if (resource == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment().filename(filename).build().toString())
                .body(resource);
    }

}
