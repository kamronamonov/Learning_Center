package uz.pdp.course.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.course.model.Course;
import uz.pdp.course.service.CourseService;

import java.io.IOException;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String list(
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "maxPrice", required = false) Double maxPrice,
            Model model
    ) {
        model.addAttribute("courses", courseService.findFiltered(search, maxPrice));
        model.addAttribute("search", search);
        model.addAttribute("maxPrice", maxPrice);
        return "course/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("course", new Course());
        return "course/add";
    }

    @PostMapping("/add")
    public String saveCourse(
            @ModelAttribute("course") Course course,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile
    ) throws IOException {
        courseService.save(course, imageFile);
        return "redirect:/courses";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("course", courseService.findById(id));
        return "course/view";
    }
}