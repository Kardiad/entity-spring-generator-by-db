package com.ticketsystem.init.infrastructure.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.lang.String;

@Entity
@Table(name = "task")
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "title", length = 100, nullable = false)
	private String title;

	@Column(name = "description", length = 65535, nullable = true)
	private String description;

	@Column(name = "created_by", nullable = true)
	private Long createdBy;

	@Column(name = "sprint_id", nullable = true)
	private Long sprintId;

	@Column(name = "status_id", nullable = true)
	private Long statusId;

	@Column(name = "created_at", nullable = true)
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = true)
	private LocalDateTime updatedAt;



	public Task(Long id, String title, String description, Long createdBy, Long sprintId, Long statusId, LocalDateTime createdAt, LocalDateTime updatedAt) {
		this.id = id;
		this.title = title;
		this.description = description;
		this.createdBy = createdBy;
		this.sprintId = sprintId;
		this.statusId = statusId;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}


	public Task() {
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

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getSprintId() {
		return this.sprintId;
	}

	public void setSprintId(Long sprintId) {
		this.sprintId = sprintId;
	}

	public Long getStatusId() {
		return this.statusId;
	}

	public void setStatusId(Long statusId) {
		this.statusId = statusId;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDateTime getUpdatedAt() {
		return this.updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}
