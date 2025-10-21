package com.gefersonholdorf.tasks.services;

import com.gefersonholdorf.tasks.entities.Task;
import com.gefersonholdorf.tasks.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    public List<Task> findAll() {
        return taskRepository.findAll();
    }
    
    public Task findById(Long id) {
        Optional<Task> task = taskRepository.findById(id);
        return task.orElseThrow(() -> new RuntimeException("Task não encontrada"));
    }
    
    public Task save(Task task) {
        return taskRepository.save(task);
    }
    
    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }
}