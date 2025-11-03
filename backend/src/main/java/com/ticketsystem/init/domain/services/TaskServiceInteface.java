package com.ticketsystem.init.domain.services;

import com.ticketsystem.init.application.dtos.TaskDTO;
import com.ticketsystem.init.domain.entities.TaskDAO;

public interface TaskServiceInteface {
    public TaskDTO create(TaskDAO taskDAO);
}
