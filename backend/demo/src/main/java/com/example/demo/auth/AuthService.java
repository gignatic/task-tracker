package com.example.demo.auth;


import com.example.demo.auth.dto.LoginRequest;
import com.example.demo.auth.dto.RegisterRequest;
import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository repo,PasswordEncoder encoder){
        this.repo=repo;
        this.encoder=encoder;
    }

    public void register(RegisterRequest request){
        User user=new User();
        user.setUsername(request.username);
        user.setPassword(encoder.encode(request.password));
        repo.save(user);
    }

    public boolean login(LoginRequest req){
        User user=repo.findByUsername(req.username).orElse(null);

        if(user==null){
            return false;
        }

        return encoder.matches(req.password,user.getPassword());
    }


}
