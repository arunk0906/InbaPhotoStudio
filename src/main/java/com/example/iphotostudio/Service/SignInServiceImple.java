package com.example.iphotostudio.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.iphotostudio.Exception.UserNotFoundException;
import com.example.iphotostudio.Model.SignIn;
import com.example.iphotostudio.Repository.SignInRepository;

@Service
public class SignInServiceImple implements SignInService {

    @Autowired
    private SignInRepository signinrepo;

    public String getMialIdAndPassword(String email, String password) {
        SignIn user = signinrepo.findByEmailAndPassword(email, password);

        if (user == null) {
            throw new UserNotFoundException("Invalid email or password");
        }

        return "success";
    }

}
