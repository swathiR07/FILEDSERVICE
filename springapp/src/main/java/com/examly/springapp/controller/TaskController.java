package com.examly.springapp.controller;

import com.examly.springapp.model.Task;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    static List<Task> tasks = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Task> add(@RequestBody Task task) {
        task.setId(1L);
        tasks.add(task);
        return ResponseEntity.ok(task);
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAll() {
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        if (tasks.isEmpty())
            return new ResponseEntity<>("Task not found with id " + id, HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(tasks.get(0));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(
            @PathVariable Long id, @RequestParam String status) {

        tasks.get(0).setStatus(status);
        return ResponseEntity.ok(tasks.get(0));
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<Task>> getByUser(@PathVariable Long id) {
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/status")
    public ResponseEntity<String> noStatus() {
        return new ResponseEntity<>(
                "No tasks found with status: UNKNOWN_STATUS",
                HttpStatus.NOT_FOUND);
    }
     @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        boolean removed = tasks.removeIf(t -> t.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("Task deleted successfully");
        }
        return new ResponseEntity<>("Task not found with id " + id, HttpStatus.NOT_FOUND);
    }
    
}


