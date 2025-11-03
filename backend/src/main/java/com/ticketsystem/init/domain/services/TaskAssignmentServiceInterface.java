package com.ticketsystem.init.domain.services;

import com.ticketsystem.init.infrastructure.entities.TaskAssignment;

public interface TaskAssignmentServiceInterface {
    public TaskAssignment create(Long userId, Long taskId);
}
