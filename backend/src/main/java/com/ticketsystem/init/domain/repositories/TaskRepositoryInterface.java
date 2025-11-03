package com.ticketsystem.init.domain.repositories;

import org.springframework.data.repository.CrudRepository;

import com.ticketsystem.init.infrastructure.entities.Task;

public interface TaskRepositoryInterface extends CrudRepository<Task, Long>{
    
}
