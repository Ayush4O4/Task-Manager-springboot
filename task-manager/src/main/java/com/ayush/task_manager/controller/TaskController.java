package com.ayush.task_manager.controller;

import com.ayush.task_manager.dto.TaskRequestDto;
import com.ayush.task_manager.dto.TaskResponseDto;
import com.ayush.task_manager.entity.TaskStatus;
import com.ayush.task_manager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public List<TaskResponseDto> getAllTasksOfLoggedInUser(){
        return taskService.getTasks();
    }

    @GetMapping("/{id}")
    public TaskResponseDto getTaskByTaskIdOfLoggedInUser(@PathVariable Long id){
        return taskService.getTaskWithTaskId(id);
    }

    @PostMapping
    public TaskResponseDto createTaskOfLoggedInUser(@RequestBody TaskRequestDto taskRequestDto){
        return taskService.createTask(taskRequestDto);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id){
        return taskService.deleteTask(id);
    }

    @PutMapping("/{id}")
    public TaskResponseDto updateTask(@PathVariable Long id,@RequestBody TaskRequestDto taskRequestDto){
        return taskService.updateTask(id,taskRequestDto);
    }

    @PatchMapping("/{id}")
    public TaskResponseDto updateStatus(@PathVariable Long id, @RequestParam TaskStatus status){
        return taskService.updateStatus(id,status);
    }

}
