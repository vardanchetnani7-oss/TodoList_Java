package com.todoapp.todoapp.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.todoapp.todoapp.models.task;
import com.todoapp.todoapp.services.Taskservice;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;




@Controller
@RequestMapping("/")


public class taskController {

    private final Taskservice taskservice;
    
    public taskController(Taskservice taskService){
        this.taskservice = taskService;
    }

    @GetMapping
    public String getTasks(Model model){
        List<task> tasks = taskservice.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @PostMapping
    public String createTasks(@RequestParam String title){
        taskservice.createTask(title);
        return "redirect:/";
    }
    
    @GetMapping("/{id}/delete")
    public String deleteTasks(@PathVariable Long id){
       taskservice.deleteTask(id);
        return "redirect:/";
    }

     @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
       taskservice.toggleTask(id);
        return "redirect:/";
    }

}
