package edu.carroll.cs341.web.controller;

import edu.carroll.cs341.service.LoginService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {
    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public String loginGet() {
        return "login";
    }

    @PostMapping("/login")
    public String loginPost(@RequestParam String username, @RequestParam String password, Model model ,RedirectAttributes attrs) {
        if (username == null || username.length() < 6) {
            model.addAttribute("usernameError", "Username must be at least 6 characters long");
            return "login";
        }
        if (password == null || password.length() < 8) {
            model.addAttribute("passwordError", "Password must be at least 8 characters long");
            return "login";
        }
        if (!loginService.validateUser(username, password)) {
            model.addAttribute("loginError", "Username and password do not match known users");
            return "login";
        }
        attrs.addAttribute("username", username);
        return "redirect:/loginSuccess";
    }

    @GetMapping("/loginSuccess")
    public String loginSuccess(String username, Model model) {
        model.addAttribute("username", username);
        return "loginSuccess";
    }

    @GetMapping("/loginFailure")
    public String loginFailure() {
        return "loginFailure";
    }
}