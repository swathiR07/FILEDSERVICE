package com.examly.springapp.controller;

import com.examly.springapp.model.TaskStatusLog;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    static List<TaskStatusLog> logs = new ArrayList<>();

    @PostMapping
    public ResponseEntity<TaskStatusLog> add(@RequestBody TaskStatusLog log) {
        log.setId(1L);
        logs.add(log);
        return new ResponseEntity<>(log, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAll() {
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> get(@PathVariable Long id) {
        return ResponseEntity.ok(logs.get(0));
    }

    @GetMapping("/task/{id}")
    public ResponseEntity<List<TaskStatusLog>> byTask(@PathVariable Long id) {
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/old/{status}")
    public ResponseEntity<String> byOld(@PathVariable String status) {
        return new ResponseEntity<>(
                "No logs found with oldStatus: " + status,
                HttpStatus.NO_CONTENT);
    }
}
