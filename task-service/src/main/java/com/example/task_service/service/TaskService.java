package com.example.task_service.service;

import java.util.List;

import com.example.task_service.dto.TaskDto;
import com.example.task_service.model.Task;

public interface TaskService {

    Task createTask(TaskDto taskDto);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Long id, TaskDto taskDto);

    void deleteTask(Long id);
}