package com.example.iphotostudio.Service;

import org.springframework.stereotype.Service;

import com.example.iphotostudio.Model.SignIn;

@Service
public interface SignInService {
    public String getMialIdAndPassword(String emial,String password);
}
