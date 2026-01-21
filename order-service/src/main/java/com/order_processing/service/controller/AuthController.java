package com.order_processing.service.controller;

import com.order_processing.service.dto.AuthRequest;
import com.order_processing.service.dto.AuthResponse;
import com.order_processing.service.security.UserInfoDetails;
import com.order_processing.service.security.util.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthController(JwtService jwtService, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @GetMapping("/test")
    public ResponseEntity<String> getTest(){
        return ResponseEntity.ok("This is testing");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.username(), authRequest.password())
        );

        if(authentication.isAuthenticated()){

            UserInfoDetails userInfoDetails = (UserInfoDetails) authentication.getPrincipal();
            assert userInfoDetails != null;
            String token = jwtService.generateToken(userInfoDetails);

            return ResponseEntity.ok(new AuthResponse(token));

        } else {

            throw new UsernameNotFoundException("Invalid Credentials");
        }
    }
}
