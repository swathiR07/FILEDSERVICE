package com.examly.springapp.repository;

import com.examly.springapp.model.TaskStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskStatusLogRepository extends JpaRepository<TaskStatusLog, Long> {
}
