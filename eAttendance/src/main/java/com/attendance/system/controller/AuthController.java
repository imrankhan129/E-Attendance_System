package com.attendance.system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/")
public class AuthController {

    // Show login page
    @GetMapping("login")
    public String login() {
        return "login"; // refers to /WEB-INF/jsp/login.jsp
    }

    // Handle login submission
    @PostMapping("login")
    public String handleLogin(@RequestParam String username,
                              @RequestParam String password,
                              HttpSession session,
                              Model model) {

        // Demo credentials (replace with DB check later)
        if ("admin@gmail.com".equals(username) && "1234".equals(password)) {
            session.setAttribute("username", username);
            return "redirect:/dashboard"; // redirect to next page
        } else {
            model.addAttribute("error", true);
            return "login"; // stay on login.jsp
        }
    }

    // Example dashboard page (for testing)
    @GetMapping("dashboard")
    public String dashboard(HttpSession session, Model model) {
        Object user = session.getAttribute("username");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("username", user);
        return "dashboard"; // dashboard.jsp
    }
}
