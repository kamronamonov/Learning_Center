package uz.pdp.group.controller;

import jakarta.servlet.http.Cookie;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.group.dto.GroupDto;
import uz.pdp.group.entity.Group;
import uz.pdp.group.service.GroupService;

import javax.swing.*;
import java.io.IOException;

@Controller
@RequestMapping("/groups")
public class GroupController {


    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }


    @GetMapping
    public String list(Model model,
                       @CookieValue(value = "lastGroup", required = false) String lastGroup) {
        model.addAttribute("groups", groupService.findAll());
        model.addAttribute("lastGroup", lastGroup);
        return "group/list";
    }


    @GetMapping("/add")
    public String addPage() {
        return "group/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute GroupDto groupDto,
                      @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {
        groupService.save(groupDto, file);
        return "redirect:groups";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        groupService.delete(id);
        return "redirect:";
    }

    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable("id") Integer id, HttpServletResponse response){
        Group group = groupService.findById(id);

        Cookie cookie = new Cookie("lastGroup", group.getName());
        cookie.setPath("/");
        response.addCookie(cookie);

        ModelAndView modelAndView = new ModelAndView("group/view");
        modelAndView.addObject("group",group);
        return modelAndView;
    }


}
