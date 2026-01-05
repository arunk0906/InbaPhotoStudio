package com.example.iphotostudio.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.iphotostudio.Model.SignIn;
@Repository
public interface SignInRepository extends JpaRepository<SignIn,Integer> {

   public SignIn findByEmailAndPassword(String email, String password);

}
