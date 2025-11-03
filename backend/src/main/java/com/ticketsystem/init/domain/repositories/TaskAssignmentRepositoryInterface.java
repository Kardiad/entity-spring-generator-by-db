package com.ticketsystem.init.domain.repositories;

import org.springframework.data.repository.CrudRepository;

import com.ticketsystem.init.infrastructure.entities.TaskAssignment;


public interface TaskAssignmentRepositoryInterface extends CrudRepository<TaskAssignment, Long> {

}
