package com.saikiran.financedashboard.auth.service;

import com.saikiran.financedashboard.auth.model.CustomUserDetails;
import com.saikiran.financedashboard.auth.model.User;
import com.saikiran.financedashboard.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;




@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                                  .orElseThrow(() -> new UsernameNotFoundException("user not found"));



        return new CustomUserDetails(user);
    }

}
