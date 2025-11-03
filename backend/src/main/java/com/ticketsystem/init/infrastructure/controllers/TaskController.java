package com.ticketsystem.init.infrastructure.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketsystem.init.application.dtos.TaskDTO;
import com.ticketsystem.init.application.usecases.CreateTaskUseCase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired CreateTaskUseCase createTaskUseCase;
    
    @PostMapping()
    public ResponseEntity<?> create(@RequestBody TaskDTO entity) {
        System.out.println(entity);
        TaskDTO task = createTaskUseCase.execute(entity);
        if(task != null ){
            return ResponseEntity.status(HttpStatus.OK).body(task);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("You need to set a name, user id, sprint id and status id");
    }
    

}
