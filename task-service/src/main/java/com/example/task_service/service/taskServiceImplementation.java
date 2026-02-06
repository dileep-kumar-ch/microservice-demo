package com.example.task_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task_service.dto.TaskDto;
import com.example.task_service.model.Task;

@Service
public class taskServiceImplementation implements TaskService {

    private final com.example.task_service.repository.taskRepository taskRepository;

    public taskServiceImplementation(com.example.task_service.repository.taskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(TaskDto dto) {
        Task task = new Task(
                dto.getTitle(),
                dto.getDescription(),
                dto.isCompleted()
        );
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    @Override
    public Task updateTask(Long id, TaskDto dto) {
        Task task = getTaskById(id);

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setCompleted(dto.isCompleted());

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}