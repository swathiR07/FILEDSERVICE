package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {

    private static final List<TaskAssignment> assignments = new ArrayList<>();

    @Override
    public List<TaskAssignment> getAssignmentsByUser(Long userId) {
        return assignments;
    }
}
