package com.arr.studentmanagementapp;

import com.arr.studentmanagementapp.model.AuthRequest;
import com.arr.studentmanagementapp.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authManager;

    @PostMapping("/login")
    public String generateToken(@RequestBody AuthRequest authRequest) {
        var auth = new UsernamePasswordAuthenticationToken(
                authRequest.getUsername(), authRequest.getPassword());
        authManager.authenticate(auth);
        return jwtUtil.generateToken(authRequest.getUsername());
    }
}
