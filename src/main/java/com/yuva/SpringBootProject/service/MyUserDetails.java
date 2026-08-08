package com.yuva.SpringBootProject.service;

import com.yuva.SpringBootProject.model.Users;
import com.yuva.SpringBootProject.repo.UserRepo;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;


public class MyUserDetails implements UserDetails {

    private Users user ;

    public MyUserDetails(Users user) {
        this.user=user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new GrantedAuthority() {
            @Override
            public @Nullable String getAuthority() {
                return "USER";
            }
        });
    }

    @Override
    public @Nullable String getPassword() {
        return user.getPassword() ;
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }
}
