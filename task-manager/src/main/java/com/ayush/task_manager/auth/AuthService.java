package com.ayush.task_manager.auth;

import com.ayush.task_manager.entity.User;
import com.ayush.task_manager.exception.UserAlreadyExistException;
import com.ayush.task_manager.jwt.JwtUtil;
import com.ayush.task_manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public String userLogin(String username,String password){
       authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));
       return jwtUtil.generateToken(username);
    }

    public String registerUser(String username,String password){
        if(userRepository.findByUsername(username).isPresent()){
            throw new UserAlreadyExistException("user with username "+username+" already exist");
        }

        String hashedPassword=passwordEncoder.encode(password);
        User user=new User();
        user.setUsername(username);
        user.setPassword(hashedPassword);
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return "user registered";
    }

    public String registerAdmin(String username,String password){
        if(userRepository.findByUsername(username).isPresent()){
            throw new UserAlreadyExistException("user with username "+username+" already exist");
        }

        String hashedPassword=passwordEncoder.encode(password);
        User user=new User();
        user.setUsername(username);
        user.setPassword(hashedPassword);
        user.setRole("ROLE_ADMIN");
        userRepository.save(user);
        return "admin registered";
    }

}
