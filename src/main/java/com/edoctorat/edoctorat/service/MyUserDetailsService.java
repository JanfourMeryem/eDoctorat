package com.edoctorat.edoctorat.service;

import com.edoctorat.edoctorat.repository.AuthUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final AuthUserRepository users;

    public MyUserDetailsService(AuthUserRepository users) {
        this.users = users;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return users.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException(username));
    }
}
