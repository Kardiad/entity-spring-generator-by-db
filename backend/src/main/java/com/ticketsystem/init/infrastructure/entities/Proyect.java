package com.ticketsystem.init.infrastructure.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.lang.String;
import java.lang.Long;

@Entity
@Table(name = "proyect")
public class Proyect {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "created_by", nullable = true)
	private Long createdBy;
	
	@Column(name = "description", length = 65535, nullable = true)
	private String description;

	@Column(name = "name", length = 100, nullable = false)
	private String name;

	@Column(name = "status_id", nullable = true)
	private Long statusId;

	@Column(name = "updated_at", nullable = true)
	private LocalDateTime updatedAt;

	@Column(name = "created_at", nullable = true)
	private LocalDateTime createdAt;

	public Proyect() {
	}

	public Proyect(
		Long createdBy, 
		String name, 
		String description, 
		Long statusId, 
		LocalDateTime updatedAt, 
		LocalDateTime createdAt
	) {
		this.createdBy = createdBy;
		this.name = name;
		this.description = description;
		this.statusId = statusId;
		this.updatedAt = updatedAt;
		this.createdAt = createdAt;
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

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getStatusId() {
		return this.statusId;
	}

	public void setStatusId(Long statusId) {
		this.statusId = statusId;
	}

	public LocalDateTime getUpdatedAt() {
		return this.updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}
