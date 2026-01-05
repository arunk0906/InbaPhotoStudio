package com.example.iphotostudio.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.iphotostudio.Model.SignIn;
import com.example.iphotostudio.Service.SignInService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/signin")
@CrossOrigin(origins = "http://localhost:5173")
public class SignInController {

    @Autowired
    private SignInService signinser;

    @GetMapping("/getuser")
    public String getMailIdAndPassword(@RequestParam String email, @RequestParam String password) {
        return signinser.getMialIdAndPassword(email, password);
    }

}
