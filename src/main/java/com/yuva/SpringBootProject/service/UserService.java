package com.yuva.SpringBootProject.service;

import com.yuva.SpringBootProject.model.Users;
import com.yuva.SpringBootProject.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    @Autowired
    AuthenticationManager authManager;

    @Autowired
    JwtService jwtService;

    BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(10);

    public Users register(Users user){
        try {
            user.setPassword(bcrypt.encode(user.getPassword()));
            return userRepo.save(user);
        }
        catch(Exception e){
            System.out.println("user was not registered");
        }
        return new Users();
    }

    public String verify(Users user) {
        Authentication authentication =
                authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(authentication.isAuthenticated()){
            Map<String,Object> claims = new HashMap<>();
            claims.put("role","USER");
            claims.put("userId", user.getId());
            return jwtService.generateToken(user.getUsername(),claims);
        }
        return "fail";
    }
}
