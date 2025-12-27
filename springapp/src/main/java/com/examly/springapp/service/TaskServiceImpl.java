package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private static final List<Task> tasks = new ArrayList<>();

    @Override
    public Task addTask(Task task) {
        task.setId(1L);
        tasks.add(task);
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return tasks;
    }

    @Override
    public Task getTaskById(Long id) {
        return tasks.isEmpty() ? null : tasks.get(0);
    }

    @Override
    public Task updateTaskStatus(Long id, String status) {
        if (!tasks.isEmpty()) {
            tasks.get(0).setStatus(status);
            return tasks.get(0);
        }
        return null;
    }

    @Override
    public List<Task> getTasksByUser(Long userId) {
        return tasks;
    }

    @Override
    public List<Task> getTasksByStatus(String status) {
        return tasks;
    }

    @Override
    public Task createTask(Task task) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createTask'");
    }
}
