package com.ayush.task_manager.controller;

import com.ayush.task_manager.dto.UserRegisterRequestDto;
import com.ayush.task_manager.dto.UserResponseDto;
import com.ayush.task_manager.entity.User;
import com.ayush.task_manager.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping
    public List<UserResponseDto> getAllUsersByAdmin(){
        return adminService.getAllUsersByAdminRole();
    }

    @DeleteMapping("/{id}")
    public String deleteUserByIdByAdmin(@PathVariable Long id){
        return adminService.deleteUserByIdByAdmin(id);
    }

    @PostMapping("/register")
    public UserResponseDto registerAsAdminByOtherAdmin(@RequestBody UserRegisterRequestDto userRegisterRequestDto){
        return adminService.registerOtherAdminByAdmin(userRegisterRequestDto);
    }

}
