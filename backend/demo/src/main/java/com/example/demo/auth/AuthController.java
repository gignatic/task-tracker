package com.example.demo.auth;


import com.example.demo.auth.dto.LoginRequest;
import com.example.demo.auth.dto.RegisterRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service){
        this.service=service;
    }

    @PostMapping("/register")
    public String Register(@RequestBody RegisterRequest req){
        service.register(req);
        return "User Registered";
    }

    @PostMapping("/login")
    public String Login(@RequestBody LoginRequest req){
        boolean sucess=service.login(req);

        return sucess ?"Login successful" :"Invalid credentials";
    }


}
