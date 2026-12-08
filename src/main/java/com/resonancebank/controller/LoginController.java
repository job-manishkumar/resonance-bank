package com.resonancebank.controller;

import com.resonancebank.dao.request.LoginUser;
import com.resonancebank.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {

    private final AuthenticationManager authenticationManager;

    public LoginController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody LoginUser loginUser){
        try{
            Authentication authentication =
                    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginUser.getUsername(),
                            loginUser.getPassword()));
            return ResponseEntity.ok(Map.of("SUCCESS","Login successful"));
        }
        catch (DisabledException e){
            return ResponseEntity.ok(Map.of("ERROR","User is disable"));
        }
        catch (LockedException | BadCredentialsException e){
            return ResponseEntity.ok(Map.of("ERROR","Invalid username or password"));
        }
    }

}
