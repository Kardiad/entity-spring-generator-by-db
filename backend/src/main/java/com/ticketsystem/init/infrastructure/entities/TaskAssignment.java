package com.ticketsystem.init.infrastructure.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.lang.Integer;

@Entity
@Table(name = "task_assignment")
public class TaskAssignment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "task_id", nullable = true)
	private Long taskId;

	@Column(name = "user_id", nullable = true)
	private Long userId;

	@Column(name = "assigned_at", nullable = true)
	private LocalDateTime assignedAt;

	public TaskAssignment() {
	}


	public TaskAssignment(Long id, Long taskId, Long userId, LocalDateTime assignedAt) {
		this.id = id;
		this.taskId = taskId;
		this.userId = userId;
		this.assignedAt = assignedAt;
	}
	

	public LocalDateTime getAssignedAt() {
		return this.assignedAt;
	}

	public void setAssignedAt(LocalDateTime assignedAt) {
		this.assignedAt = assignedAt;
	}

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTaskId() {
		return this.taskId;
	}

	public void setTaskId(Long taskId) {
		this.taskId = taskId;
	}

	public Long getUserId() {
		return this.userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

}
