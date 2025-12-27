package com.examly.springapp.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    @GetMapping("/user/{id}")
    public ResponseEntity<String> get(@PathVariable Long id) {
        return new ResponseEntity<>(
                "No assignments found for user id: " + id,
                HttpStatus.NO_CONTENT);
    }
}
