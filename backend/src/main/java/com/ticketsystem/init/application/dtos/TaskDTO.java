package com.ticketsystem.init.application.dtos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ticketsystem.init.infrastructure.entities.Proyect;
import com.ticketsystem.init.infrastructure.entities.Sprint;
import com.ticketsystem.init.infrastructure.entities.Statuses;
import com.ticketsystem.init.infrastructure.entities.Task;
import com.ticketsystem.init.infrastructure.entities.User;

public class TaskDTO {

    private Long id;
    private String title;
    private String description;
    private Long statusId;
    private StatusesDTO status;
    private Long sprintId;
    private SprintDTO sprint;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
    private Long createdBy;
    private UserDTO user;
    private List<Long> usersAssignedIds;
    private List<UserDTO> usersAssigned;
    
    public TaskDTO(
        Long id,
        String title,
        String description,
        Long statusId,
        StatusesDTO status,
        Long sprintId,
        SprintDTO sprint,
        LocalDateTime updatedAt,
        LocalDateTime createdAt,
        Long createdBy,
        UserDTO user,
        List<Long> usersAssignedIds,
        List<UserDTO> usersAssigned
    ){
        System.out.println(usersAssignedIds);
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
        this.usersAssignedIds = usersAssignedIds == null ? new ArrayList<Long>() : usersAssignedIds;
        this.usersAssigned = usersAssigned;
    }


    public TaskDTO() {}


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

    public StatusesDTO getStatus() {
        return this.status;
    }

    public void setStatus(StatusesDTO status) {
        this.status = status;
    }

    public Long getSprintId() {
        return this.sprintId;
    }

    public void setSprintId(Long sprintId) {
        this.sprintId = sprintId;
    }

    public SprintDTO getSprint() {
        return this.sprint;
    }

    public void setSprint(SprintDTO sprint) {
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

    public UserDTO getUser() {
        return this.user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }


    public List<Long> getUsersAssignedIds() {
        return this.usersAssignedIds;
    }

    public void setUsersAssignedIds(List<Long> usersAssignedIds) {
        this.usersAssignedIds = usersAssignedIds;
    }

    public List<UserDTO> getUsersAssigned() {
        return this.usersAssigned;
    }

    public void setUsersAssigned(List<UserDTO> usersAssigned) {
        this.usersAssigned = usersAssigned;
    }


    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", statusId='" + getStatusId() + "'" +
            ", status='" + getStatus() + "'" +
            ", sprintId='" + getSprintId() + "'" +
            ", sprint='" + getSprint() + "'" +
            ", updatedAt='" + getUpdatedAt() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", user='" + getUser() + "'" +
            ", usersAssignedIds='" + getUsersAssignedIds() + "'" +
            ", usersAssigned='" + getUsersAssigned() + "'" +
            "}";
    }



    public TaskDTO fromEntities(Task task, Statuses status, User userCreateTask, List<User> assignedUsers, Sprint sprint, Proyect proyect){
        this.id = task.getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.statusId = task.getStatusId();
        this.status = new StatusesDTO().fromEntities(status);
        this.sprintId = task.getSprintId();
        this.sprint = new SprintDTO().fromEntities(sprint, proyect, userCreateTask, status, status);
        this.updatedAt = task.getUpdatedAt();
        this.createdAt = task.getCreatedAt();
        this.createdBy = task.getCreatedBy();
        this.user = new UserDTO().fromEntities(userCreateTask);
        this.usersAssignedIds = assignedUsers.stream().map((User user)-> new UserDTO().fromEntities(userCreateTask).getId()).toList();
        this.usersAssigned = assignedUsers.stream().map((User user)-> new UserDTO().fromEntities(user)).toList();
        return this;
    }

}
