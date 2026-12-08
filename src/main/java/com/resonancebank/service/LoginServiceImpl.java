package com.resonancebank.service;

import com.resonancebank.entity.Users;
import com.resonancebank.repository.LoginRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {

    private final LoginRepository loginRepository;

    public LoginServiceImpl(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users existingUser = loginRepository.findByUserName(username).orElseThrow(() -> new UsernameNotFoundException("User is not found!"));
        return User.builder().username(existingUser.getUserName())
                .password(existingUser.getHashPassword())
                .disabled(!existingUser.isActive())
                .accountLocked(existingUser.isDeleted())
                .roles("USER")
                .build();

    }
}
