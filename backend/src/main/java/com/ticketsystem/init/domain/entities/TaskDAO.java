package com.ticketsystem.init.domain.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TaskDAO {

    private Long id;
    private String title;
    private String description;
    private Long statusId;
    private StatusesDAO status;
    private Long sprintId;
    private SprintDAO sprint;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
    private Long createdBy;
    private UserDAO user;
    private List<Long> usersAssingedId;
    private List<Map<Long,UserDAO>> usersAsinged;
    
    public TaskDAO(
        Long id,
        String title,
        String description,
        Long statusId,
        StatusesDAO status,
        Long sprintId,
        SprintDAO sprint,
        LocalDateTime updatedAt,
        LocalDateTime createdAt,
        Long createdBy,
        UserDAO user,
        List<Long> usersAssingedId,
        List<Map<Long,UserDAO>> usersAsigned
    ){
        this.id = id;
        this.title = title;
        this.description = description;
        this.statusId = statusId;
        this.status = status;
        this.sprintId = sprintId;
        this.sprint = sprint;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
        this.user = user;
        this.usersAssingedId = usersAssingedId == null ? new ArrayList<Long>() : usersAssingedId;
        this.usersAsinged = usersAsigned;

    }


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public Long getStatusId() {
        return this.statusId;
    }

    public void setStatusId(Long statusId) {
        this.statusId = statusId;
    }

    public StatusesDAO getStatus() {
        return this.status;
    }

    public void setStatus(StatusesDAO status) {
        this.status = status;
    }

    public Long getSprintId() {
        return this.sprintId;
    }

    public void setSprintId(Long sprintId) {
        this.sprintId = sprintId;
    }

    public SprintDAO getSprint() {
        return this.sprint;
    }

    public void setSprint(SprintDAO sprint) {
        this.sprint = sprint;
    }

    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getCreatedBy() {
        return this.createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public UserDAO getUser() {
        return this.user;
    }

    public void setUser(UserDAO user) {
        this.user = user;
    }



    public List<Long> getUsersAssingedId() {
        return this.usersAssingedId;
    }

    public void setUsersAssingedId(List<Long> usersAssingedId) {
        this.usersAssingedId = usersAssingedId;
    }

    public List<Map<Long,UserDAO>> getUsersAsinged() {
        return this.usersAsinged;
    }

    public void setUsersAsinged(List<Map<Long,UserDAO>> usersAsinged) {
        this.usersAsinged = usersAsinged;
    }


    
}
