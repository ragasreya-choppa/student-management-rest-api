package com.example.springdemo.controller;

import com.example.springdemo.dto.LoginRequest;
import com.example.springdemo.dto.LoginResponse;
import com.example.springdemo.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {

        try{

            Authentication authenticationRequest = new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());
            Authentication authentication = authenticationManager.authenticate(authenticationRequest);

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            String token = jwtService.generateToken(userDetails);

            LoginResponse response = new LoginResponse(token, "Bearer", jwtService.getExpirationMS()/1000);


            return ResponseEntity.ok().header("Cache-Control", "no-store").body(response);

        }

        catch(AuthenticationException e)
        {
            return ResponseEntity.status(401)
                    .body(Map.of("status",401,
                            "error", "Unauthorized",
                            "message","Authentication failed"));
        }


    }

    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(Authentication authentication)
    {
        List<String> authorities = authentication.getAuthorities().stream()
                .map(authority-> authority.getAuthority())
                .toList();

        return Map.of("username", authentication.getName(), "authenticated", authentication.isAuthenticated(), "authorities", authorities);
    }
}