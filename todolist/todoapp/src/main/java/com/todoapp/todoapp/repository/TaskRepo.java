package com.todoapp.todoapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.todoapp.todoapp.models.task;

public interface TaskRepo extends JpaRepository<task, Long>{
}  
    

