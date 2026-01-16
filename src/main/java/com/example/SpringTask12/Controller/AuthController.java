package com.example.SpringTask12.Controller;


import com.example.SpringTask12.Entity.LoginRequest;
import com.example.SpringTask12.Entity.LoginResponse;
import com.example.SpringTask12.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {


    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    JwtUtil  jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {

        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
        );
        String jwtToken = jwtUtil.generateToken(authenticate);
        LoginResponse loginResponse = new LoginResponse(loginRequest.getEmail(), jwtToken);
        return new ResponseEntity<>(loginResponse, HttpStatus.OK);
    }


}
