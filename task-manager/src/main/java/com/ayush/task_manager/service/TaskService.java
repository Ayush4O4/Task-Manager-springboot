package com.ayush.task_manager.service;

import com.ayush.task_manager.dto.TaskRequestDto;
import com.ayush.task_manager.dto.TaskResponseDto;
import com.ayush.task_manager.entity.Task;
import com.ayush.task_manager.entity.TaskStatus;
import com.ayush.task_manager.entity.User;
import com.ayush.task_manager.exception.TaskNotFoundException;
import com.ayush.task_manager.exception.UnAuthorizedException;
import com.ayush.task_manager.repository.TaskRepository;
import com.ayush.task_manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    private User getLoggedInUser(){
        String username=SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("user not found"));
    }

    public TaskResponseDto createTask(TaskRequestDto taskRequestDto){

        User user=getLoggedInUser();

        Task task=new Task();
        task.setTitle(taskRequestDto.getTitle());
        task.setDescription(taskRequestDto.getDescription());
        task.setDueDate(taskRequestDto.getDueDate());
        task.setUser(user);
        Task savedTask=taskRepository.save(task);

        return new TaskResponseDto(savedTask.getId(),savedTask.getTitle(),
                savedTask.getDescription(),savedTask.getCreatedAt(),savedTask.getDueDate(),savedTask.getStatus());
    }

    public List<TaskResponseDto> getTasks(){
       User user=getLoggedInUser();
        List<Task> tasks=taskRepository.findByUser(user);
        List<TaskResponseDto> response=tasks.stream()
                .map(task->new TaskResponseDto(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getCreatedAt(),
                        task.getDueDate(),
                        task.getStatus()
                ))
                .collect(Collectors.toList());

        return response;
    }


    public TaskResponseDto getTaskWithTaskId(Long id){
        User currUser=getLoggedInUser();
        Task task=taskRepository.findById(id)
                .orElseThrow(()->new TaskNotFoundException("task not found with id "+id));
        User user=task.getUser();
        if(!currUser.getId().equals(user.getId())){
            throw new UnAuthorizedException("Not Allowed");
        }
        return new TaskResponseDto(task.getId(), task.getTitle(),task.getDescription(),
                task.getCreatedAt(),task.getDueDate(),task.getStatus());
    }

    public String deleteTask(Long id){
        User currUser=getLoggedInUser();
        Task task=taskRepository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException("task with given id not found"));

        User user = task.getUser();
        if(!currUser.getId().equals(user.getId())){
            throw new UnAuthorizedException("Not Allowed");
        }

        taskRepository.deleteById(id);
        return "task with task id "+id+ " deleted";
    }

    public TaskResponseDto updateTask(Long id,TaskRequestDto taskRequestDto){
        User currUser=getLoggedInUser();
        Task task=taskRepository.findById(id)
                .orElseThrow(()->new TaskNotFoundException("task with id "+id+" not found"));

        User user=task.getUser();
        if(!currUser.getId().equals(user.getId())){
            throw new UnAuthorizedException("Not Allowed");
        }
        task.setTitle(taskRequestDto.getTitle());
        task.setDescription(taskRequestDto.getDescription());
        task.setDueDate(taskRequestDto.getDueDate());

        Task savedTask=taskRepository.save(task);

        return new TaskResponseDto(savedTask.getId(), savedTask.getTitle(), savedTask.getDescription(),savedTask.getCreatedAt(),
                savedTask.getDueDate(),savedTask.getStatus());

    }

    public  TaskResponseDto updateStatus(Long id, TaskStatus status){

        User curruser=getLoggedInUser();
        Task task=taskRepository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException("task with id "+id+" not found"));

        User user=task.getUser();

        if(!curruser.getId().equals(user.getId())){
            throw new UnAuthorizedException("Not Allowed");
        }

        task.setStatus(status);

        Task savedTask=taskRepository.save(task);

        return new TaskResponseDto(savedTask.getId(), savedTask.getTitle(), savedTask.getDescription(),savedTask.getCreatedAt(),
                savedTask.getDueDate(),savedTask.getStatus());

    }


}
