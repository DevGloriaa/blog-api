package com.codewithgloria.blog.Controller;


import com.codewithgloria.blog.Model.Users;
import com.codewithgloria.blog.Model.Users;
import com.codewithgloria.blog.Service.UserService;
import com.codewithgloria.blog.dto.Logindto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/register")
    public Users userRegistration(@RequestBody Users user) {
        userService.userRegistration(user);
        return user;
    }

   @PostMapping("/login")
    public String loginUser(@RequestBody Logindto user) {
       userService.loginUser(user);
       return "Login Successful!";

   }
}
