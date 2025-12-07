package com.taskflow.auth_service.controller;
import com.taskflow.auth_service.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/auth")
public  class AuthController {
    @GetMapping
    public String showAuthPage(Model model) {

        // these model attributes connect to th:object
        model.addAttribute("loginRequest", new Object());
        model.addAttribute("signupRequest", new Object());

        return "auth"; // Thymeleaf resolves to templates/auth.html
    }
    @PostMapping("/login")
    public String handleLogin(@RequestParam("username") String username, @RequestParam("password") String password, Model model) {
        boolean isvaliduse =AuthService.validateUser(username,password);

    }
}
