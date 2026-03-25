package com.ayush.task_manager.auth;

import com.ayush.task_manager.dto.UserLoginRequestDto;
import com.ayush.task_manager.dto.UserRegisterRequestDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public String loginUserController(@Valid @RequestBody UserLoginRequestDto userRequestDto){

        return authService.userLogin(userRequestDto.getUsername(),userRequestDto.getPassword());
    }

    @PostMapping("/register")
    public String userRegisterController(@Valid @RequestBody UserRegisterRequestDto userRegisterRequestDto){

        return authService.registerUser(userRegisterRequestDto.getUsername(), userRegisterRequestDto.getPassword());
    }

}
