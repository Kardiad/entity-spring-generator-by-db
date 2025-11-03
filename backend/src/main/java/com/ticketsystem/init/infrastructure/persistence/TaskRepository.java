package com.ticketsystem.init.infrastructure.persistence;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ticketsystem.init.application.dtos.TaskDTO;
import com.ticketsystem.init.domain.entities.TaskDAO;
import com.ticketsystem.init.domain.repositories.ProyectRepositoryInterface;
import com.ticketsystem.init.domain.repositories.SprintRepositoryInterface;
import com.ticketsystem.init.domain.repositories.StatusesRepositoryInterface;
import com.ticketsystem.init.domain.repositories.TaskAssignmentRepositoryInterface;
import com.ticketsystem.init.domain.repositories.TaskRepositoryInterface;
import com.ticketsystem.init.domain.repositories.UserRepositoryInterface;
import com.ticketsystem.init.domain.services.TaskServiceInteface;
import com.ticketsystem.init.infrastructure.entities.Proyect;
import com.ticketsystem.init.infrastructure.entities.Sprint;
import com.ticketsystem.init.infrastructure.entities.Statuses;
import com.ticketsystem.init.infrastructure.entities.Task;
import com.ticketsystem.init.infrastructure.entities.TaskAssignment;
import com.ticketsystem.init.infrastructure.entities.User;

import jakarta.transaction.Transactional;

@Repository
public class TaskRepository implements TaskServiceInteface {

    private final TaskRepositoryInterface taskRepository;
    private final UserRepositoryInterface userRepository;
    private final TaskAssignmentRepositoryInterface tasksignmentRepository;
    private final StatusesRepositoryInterface statusesRepository;
    private final SprintRepositoryInterface sprintRepository;
    private final ProyectRepositoryInterface proyectRepository;

    public TaskRepository(
        TaskRepositoryInterface taskRepositoryInterface,
        UserRepositoryInterface userRepositoryInterface,
        TaskAssignmentRepositoryInterface taskAssignmentRepository,
        StatusesRepositoryInterface statusesRepositoryInterface,
        SprintRepositoryInterface sprintRepositoryInterface,
        ProyectRepositoryInterface proyectRepositoryInterface
    ){
        this.taskRepository = taskRepositoryInterface;
        this.userRepository = userRepositoryInterface;
        this.tasksignmentRepository = taskAssignmentRepository;
        this.statusesRepository = statusesRepositoryInterface;
        this.sprintRepository = sprintRepositoryInterface;
        this.proyectRepository = proyectRepositoryInterface;
    }

    @Override
    @Transactional
    public TaskDTO create(TaskDAO taskDAO) {
        // We valorate 2 cases:
        // 1º We can assing users to this task when we create the task.
        // 2º We can create the task whitout assing users
        List<User> users = new ArrayList<>();
        Task task = new Task(
            taskDAO.getId(),
            taskDAO.getTitle(), 
            taskDAO.getDescription(), 
            taskDAO.getCreatedBy(),
            taskDAO.getSprintId(), 
            taskDAO.getStatusId(),
            taskDAO.getCreatedAt(),
            taskDAO.getUpdatedAt());
        User user = this.userRepository.findById(taskDAO.getCreatedBy()).get();
        Statuses status = this.statusesRepository.findById(taskDAO.getStatusId()).get();
        Sprint sprint = this.sprintRepository.findById(taskDAO.getSprintId()).get();  
        Proyect proyect = this.proyectRepository.findById(sprint.getProyectId()).get();      
        this.taskRepository.save(task);
        //we generate a validation to generate a create task and assignament at same time        
        if(!taskDAO.getUsersAssingedId().isEmpty()){            
            users = this.assingUserToTask(task, taskDAO.getUsersAssingedId());  
        }
        return new TaskDTO().fromEntities(task, status, user, users, sprint, proyect);
    }

    @Transactional
    private List<User> assingUserToTask(Task task, Iterable<Long> usersId){
        Iterable<User> users = this.userRepository.findAllById(usersId);
        ArrayList<User> assingList = new ArrayList<User>();
        for(User user : users){
            TaskAssignment taskAssignment = new TaskAssignment(
                null, 
                task.getId(), 
                user.getId(), 
                LocalDateTime.now()
            );
            this.tasksignmentRepository.save(taskAssignment);
            assingList.add(user);
        }
        return assingList;
    }
    
}
