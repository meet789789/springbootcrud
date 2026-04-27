package com.crud1.controller;

import com.crud1.entity.Usersignup;
import com.crud1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public String singup(@RequestBody Usersignup user){

        Usersignup users =  userService.singup(user);
        return "signup successful";

    }

    @GetMapping("/users")
    public List<Usersignup> getUsers(){
        List<Usersignup> usersignup = userService.getAllUser();
        return usersignup;
    }

//    @PutMapping("/update")
//    public Usersignup update(@RequestBody Usersignup user){
//        userService.update(user);
//        return user;
//
//    }

}
