package uz.pdp.teacher.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class TeacherExceptionHandler {

    @ExceptionHandler(TeacherNotFoundException.class)
    public String notFound(TeacherNotFoundException e, HttpServletRequest request, Model model) {
        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURL());
        return "teacher/not-found";
    }

}
