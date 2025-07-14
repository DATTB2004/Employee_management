package com.example.lesson4142project.service;

import com.example.lesson4142project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.example.lesson4142project.model.User user = userRepository.findByUsername(username);
        if (user != null) {
            List<String> roleList = userRepository.getListRoleByUserId(user.getIdUser());
            List<GrantedAuthority> authorityList = roleList.stream()
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());

            return new User(user.getUsername(), user.getPassword(), authorityList);
        }
        return null;
    }
}
