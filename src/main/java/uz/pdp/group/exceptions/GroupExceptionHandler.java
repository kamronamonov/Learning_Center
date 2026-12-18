package uz.pdp.group.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GroupExceptionHandler {

    @ExceptionHandler(GroupNotFoundException.class)
    public String notFound(GroupNotFoundException e, HttpServletRequest request, Model model) {
        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURL());
        return "group/not-found";
    }

    @ExceptionHandler(GroupsFullException.class)
    public String full(GroupNotFoundException e, Model model) {
        model.addAttribute("message", e.getMessage());
        return "group/full";
    }

}
