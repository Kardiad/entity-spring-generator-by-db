package com.ticketsystem.init.domain.services;

import com.ticketsystem.init.application.dtos.StatusesDTO;
import com.ticketsystem.init.domain.entities.StatusesDAO;
import com.ticketsystem.init.infrastructure.entities.Statuses;

public interface StatusesServiceInterface {
    public StatusesDTO findOne(StatusesDAO statusDAO);
    public Statuses findById(StatusesDAO statusesDAO);
}
