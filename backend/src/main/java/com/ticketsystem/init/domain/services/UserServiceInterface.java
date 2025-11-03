package com.ticketsystem.init.domain.services;

import com.ticketsystem.init.application.dtos.UserDTO;
import com.ticketsystem.init.domain.entities.UserDAO;
import com.ticketsystem.init.infrastructure.entities.User;

public interface UserServiceInterface {
    public UserDTO saveUser(UserDAO user);    
    public UserDTO findByUsername(UserDAO user);
    public UserDTO findOne(UserDAO user);
    Iterable<User> findByIds(Iterable<Long> usersId);
}
