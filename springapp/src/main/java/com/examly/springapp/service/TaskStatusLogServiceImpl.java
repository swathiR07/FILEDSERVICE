package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {

    private static final List<TaskStatusLog> logs = new ArrayList<>();

    @Override
    public TaskStatusLog addLog(TaskStatusLog log) {
        log.setId(1L);
        logs.add(log);
        return log;
    }

    @Override
    public List<TaskStatusLog> getAllLogs() {
        return logs;
    }

    @Override
    public TaskStatusLog getLogById(Long id) {
        return logs.isEmpty() ? null : logs.get(0);
    }

    @Override
    public List<TaskStatusLog> getLogsByTask(Long taskId) {
        return logs;
    }

    @Override
    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
        return logs;
    }
}
