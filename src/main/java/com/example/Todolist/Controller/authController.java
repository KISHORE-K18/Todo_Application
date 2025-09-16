package com.example.Todolist.Controller;


import com.example.Todolist.Repository.userRepository;
import com.example.Todolist.models.Userdetails;
import com.example.Todolist.service.Userservice;
import com.example.Todolist.utils.jwtutil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor  //same as autowiring but different way to do that
@RequestMapping("/auth")
public class authController {
    private final Userservice userservice;
    private final userRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final jwtutil jwtutils;
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String,String> body) {
            String email = body.get("email");
            String password = passwordEncoder.encode(body.get("password"));

            if(userRepo.findByEmail(email).isPresent()) {
                return new ResponseEntity<>("Email Already Exists", HttpStatus.CONFLICT);
                //return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
            }
            userservice.createUser(Userdetails.builder().email(email).password(password).build());
            return new ResponseEntity<>("User created", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String,String> body) {
        String email = body.get("email");
        String password = body.get("password");
        var useroptional = userRepo.findByEmail(email);
        if(useroptional.isEmpty()) {
            return new ResponseEntity<>("User not registerd", HttpStatus.UNAUTHORIZED);
            //return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }
        Userdetails user = useroptional.get();
        if(!passwordEncoder.matches(password,useroptional.get().getPassword())) {
            return new ResponseEntity<>("Invalid user(wrong password)", HttpStatus.UNAUTHORIZED);
        }

        String token = jwtutils.generateToken(user.getEmail());
        return  ResponseEntity.ok(Map.of("token",token));
    }
}
