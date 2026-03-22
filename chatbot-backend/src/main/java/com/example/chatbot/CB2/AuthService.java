package com.example.chatbot.CB2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String register(UserRequest request){
        if(userRepository.findByUsername(request.getUsername()).isPresent()){
            throw new RuntimeException("Username already exists !");
        }

        if(request.getUsername() == null || request.getUsername().isBlank()){
            throw new RuntimeException("Username should not be empty !");
        }

        if(request.getPassword() == null || request.getPassword().isBlank()){
            throw new RuntimeException("password should not be empty !");
        }

        if(request.getPassword().length() < 6){
            throw new RuntimeException("Password be of more than 6 characters !");
        }

        Users users1 = new Users();
        users1.setUsername(request.getUsername());
        users1.setPassword(passwordEncoder.encode(request.getPassword()));


        userRepository.save(users1);

        return "User Registered Successfully !";
    }

    public String Login(AIRequest request){
        if(request.getUsername() == null || request.getUsername().isBlank()){
            throw new RuntimeException("Username should not be empty !");
        }

        if(request.getPassword() == null || request.getPassword().isBlank()){
            throw new RuntimeException("Password should not be empty !");
        }

        Users users = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found !"));

        if(!passwordEncoder.matches(request.getPassword(), users.getPassword())){
            throw new RuntimeException("Invalid Password !");
        }

        String token = jwtUtil.generateToken(users.getUsername());

        return token;
    }
}
