package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class TaskAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Task task;

    @ManyToOne
    private User user;

    public Long getId() { return id; }
    public Task getTask() { return task; }
    public User getUser() { return user; }

    public void setId(Long id) { this.id = id; }
    public void setTask(Task task) { this.task = task; }
    public void setUser(User user) { this.user = user; }
}
