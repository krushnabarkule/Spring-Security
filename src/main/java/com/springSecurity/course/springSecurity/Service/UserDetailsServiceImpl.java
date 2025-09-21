package com.springSecurity.course.springSecurity.Service;

import com.springSecurity.course.springSecurity.Model.Users;
import com.springSecurity.course.springSecurity.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user = userRepository.findByUserName(username);

        if(user == null){
            System.out.println("User Not Found");
            throw new UsernameNotFoundException("User Not Found");
        } else{
            UserDetails userDetails = User.builder()
                    .username(user.getUserName())
                    .password(user.getPassword())
                    .roles("USER")
                    .build();

            return userDetails;
        }
    }
}
