package com.example.task_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.task_service.model.Task;

@Repository
public interface taskRepository extends JpaRepository<Task, Long> {
}