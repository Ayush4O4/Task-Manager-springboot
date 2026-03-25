package com.ayush.task_manager.service;

import com.ayush.task_manager.dto.UserRegisterRequestDto;
import com.ayush.task_manager.dto.UserResponseDto;
import com.ayush.task_manager.entity.User;
import com.ayush.task_manager.exception.UserAlreadyExistException;
import com.ayush.task_manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final UserRepository userRepository;


    private final PasswordEncoder passwordEncoder;

    public List<UserResponseDto>  getAllUsersByAdminRole(){
        List<User> users = userRepository.findAll();
        List<UserResponseDto> response= users.stream()
                .map(user->new UserResponseDto(
                        user.getUsername()
                ))
                .collect(Collectors.toList());

        return response;
    }


    public String deleteUserByIdByAdmin(Long id){
        User user=userRepository.findById(id)
                        .orElseThrow(()->new RuntimeException("user not found"));
        userRepository.delete(user);
        return "User with user id "+id+" is deleted";
    }

    public UserResponseDto registerOtherAdminByAdmin(UserRegisterRequestDto userRegisterRequestDto){

        if(userRepository.findByUsername(userRegisterRequestDto.getUsername()).isPresent()){
            throw  new UserAlreadyExistException("Admin already exist");
        }

        User user=new User();
        user.setUsername(userRegisterRequestDto.getUsername());
        String hashedPassword= passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(hashedPassword);
        user.setRole("ROLE_ADMIN");
        userRepository.save(user);

        return new UserResponseDto(user.getUsername());
    }
}
