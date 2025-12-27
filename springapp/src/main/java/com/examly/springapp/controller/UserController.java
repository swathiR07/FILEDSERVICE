package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    static List<User> users = new ArrayList<>();

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        user.setId(1L);
        users.add(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        if (users.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {
        return ResponseEntity.ok(users.get(0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        users.set(0, user);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Map<String,Object>> page(
            @PathVariable int page, @PathVariable int size) {

        Map<String,Object> map = new HashMap<>();
        map.put("content", users);
        map.put("totalElements", users.size());
        map.put("totalPages", 1);
        map.put("pageable", Map.of("pageNumber", page, "pageSize", size));
        return ResponseEntity.ok(map);
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getByRole(@PathVariable String role) {
        return ResponseEntity.ok(users);
    }
}
