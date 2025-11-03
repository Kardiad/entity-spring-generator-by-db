package com.ticketsystem.init.infrastructure.persistence;
import java.time.LocalDateTime;

import com.ticketsystem.init.domain.services.TaskAssignmentServiceInterface;
import com.ticketsystem.init.infrastructure.entities.TaskAssignment;

public class TaskAssignmentRepository implements TaskAssignmentServiceInterface {

    @Override
    public TaskAssignment create(Long userId, Long taskId) {        
        return new TaskAssignment(null, userId, taskId, LocalDateTime.now());
    }
    
}
