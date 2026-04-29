package com.todoapp.todoapp.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.todoapp.todoapp.models.task;
import com.todoapp.todoapp.repository.TaskRepo;

@Service
public class Taskservice {
    
    private final TaskRepo taskRepository;

    public Taskservice (TaskRepo taskRepository) {
        this.taskRepository = taskRepository;
    }
    public List<task> getAllTasks() {
         
        return taskRepository.findAll();
    }
    public void createTask(String title) {
         task task = new task();
         task.setTitle(title);
         task.setCompleted(false);
         taskRepository.save(task);
    }

    public void deleteTask(Long id) {
         taskRepository.deleteById(id);
    }

    public void toggleTask(Long id) {
         task task = taskRepository.findById(id)
                .orElseThrow (() -> new RuntimeException("invalid task id"));
         task.setCompleted(!task.isCompleted());  // toggle
         taskRepository.save(task);
    }


}
