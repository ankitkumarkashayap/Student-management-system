package com.example.ankit_kumar_relationship_mapping.controller;

import com.example.ankit_kumar_relationship_mapping.entity.User;
import com.example.ankit_kumar_relationship_mapping.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/registerUser")
    public String registerUser(User user) {

        boolean res = service.registerUser(user);

        if (res) {
            return "redirect:/dashboard.html";
        } else {
            return "redirect:/register.html";
        }
    }
}
