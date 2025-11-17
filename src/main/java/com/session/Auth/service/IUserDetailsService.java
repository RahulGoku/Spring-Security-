package com.session.Auth.service;

import com.session.Auth.Entity.IUserPrincipal;
import com.session.Auth.Entity.Users;
import com.session.Auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class IUserDetailsService implements UserDetailsService {
    @Autowired
    UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepo.findByUserName(username);
        System.out.println(" User REsult "+user.toString());
        if(user==null) throw new UsernameNotFoundException("Incorrect UserName ");

        return new IUserPrincipal(user);
    }
}
