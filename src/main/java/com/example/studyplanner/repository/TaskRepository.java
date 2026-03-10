package com.example.studyplanner.repository;

import com.example.studyplanner.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findBySubject(String subject);
    List<Task> findByPriority(String priority);
    List<Task> findByStatus(String status);
    // Add more custom queries if needed, e.g., by dueDate
}