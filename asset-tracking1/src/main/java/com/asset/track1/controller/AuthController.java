package com.asset.track1.controller;

import com.asset.track1.config.JwtUtil;
import com.asset.track1.dto.LoginRequestDTO;
import com.asset.track1.dto.LoginResponse;
import com.asset.track1.entities.User;
import com.asset.track1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequestDTO request){
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!user.getPassword().equals(request.getPassword()))
            throw new RuntimeException("Invalid password");

        String token = jwtUtil.generateToken(user.getUsername());

        return new LoginResponse(token);
    }

    @PostMapping("/logout")
    public String logout() {
        return "Logged out successfully";
    }

}
