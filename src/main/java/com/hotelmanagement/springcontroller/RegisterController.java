package com.hotelmanagement.springcontroller;

import com.hotelmanagement.dto.RegisterUserDTO;
import com.hotelmanagement.service.interfaces.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegisterPage(Model model) {

        model.addAttribute(
                "registerUserDTO",
                new RegisterUserDTO());

        return "register";
    }

    @PostMapping("/register")
    public String register(
            @ModelAttribute("registerUserDTO") RegisterUserDTO dto,
            Model model) {

        try {

            userService.register(dto);

            return "redirect:/spring/login";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    e.getMessage());

            return "register";
        }
    }
}