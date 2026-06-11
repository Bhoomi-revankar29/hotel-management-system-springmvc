package com.hotelmanagement.springcontroller;

import com.hotelmanagement.dto.LoginDTO;
import com.hotelmanagement.model.User;
import com.hotelmanagement.service.interfaces.UserService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String showLoginPage(Model model) {

        model.addAttribute(
                "loginDTO",
                new LoginDTO());

        return "login";
    }

    @PostMapping("/login")
    public String login(
            @ModelAttribute("loginDTO") LoginDTO dto,
            HttpSession session,
            Model model) {

        try {

            User user =
                    userService.login(dto);

            session.setAttribute(
                    "loggedInUser",
                    user);

            session.setAttribute(
                    "role",
                    user.getRole().getRoleName());

            String role =
                    user.getRole().getRoleName();

            if ("ADMIN".equalsIgnoreCase(role)) {

                return "redirect:/spring/admin/dashboard";

            } else if ("RECEPTIONIST".equalsIgnoreCase(role)) {

                return "redirect:/spring/receptionist/dashboard";

            } else {

                return "redirect:/spring/customer/dashboard";
            }

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    e.getMessage());

            return "login";
        }
    }
}