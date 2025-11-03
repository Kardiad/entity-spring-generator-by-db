package com.ticketsystem.init.application.usecases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ticketsystem.init.application.dtos.TaskDTO;
import com.ticketsystem.init.domain.entities.TaskDAO;
import com.ticketsystem.init.infrastructure.persistence.TaskRepository;

@Service
public class CreateTaskUseCase {

    @Autowired TaskRepository taskRepository;

    public TaskDTO execute(TaskDTO taskDTO){        
        TaskDAO taskDAO = new TaskDAO(
            taskDTO.getId(), 
            taskDTO.getTitle(), 
            taskDTO.getDescription(),
            taskDTO.getStatusId(), 
            null, 
            taskDTO.getSprintId(), 
            null, 
            taskDTO.getUpdatedAt(), 
            taskDTO.getCreatedAt(), 
            taskDTO.getCreatedBy(), 
            null,
            taskDTO.getUsersAssignedIds(),
            null
            );
        if(this.isValid(taskDAO)){
            return this.taskRepository.create(taskDAO);
        }
        return null;
    }

    private boolean isValid(TaskDAO taskDAO){
        return !taskDAO.getTitle().isEmpty() 
        && !taskDAO.getTitle().equals("")
        && taskDAO.getSprintId() != null
        && taskDAO.getStatusId() != null
        && taskDAO.getCreatedBy() != null;
    }
    
}