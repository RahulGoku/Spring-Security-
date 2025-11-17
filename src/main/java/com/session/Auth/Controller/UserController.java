package com.session.Auth.Controller;


import com.session.Auth.Entity.Users;
import com.session.Auth.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    UserRepository userRepo;

    @GetMapping("/get-user")
    public ResponseEntity<List<Users>> user(){

        List<Users> user = userRepo.findAll();

        System.out.println("User Value "+user.toString());


        if(user.isEmpty()) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(user,HttpStatus.ACCEPTED);
    }
    @GetMapping("/user-test")
    public String getUser() {
        return "User endpoint working!";
    }

    @PostMapping("/user")
    public Users user(@RequestBody  Users user){
        System.out.println(" User Value "+user);
        BCryptPasswordEncoder bCryptPasswordEncoder= new BCryptPasswordEncoder(12);

        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }
}
