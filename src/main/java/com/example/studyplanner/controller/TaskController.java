package com.example.studyplanner.controller;

import com.example.studyplanner.model.Task;
import com.example.studyplanner.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // View all tasks
    @GetMapping
    public String getAllTasks(Model model, @RequestParam(required = false) String subject,
                              @RequestParam(required = false) String priority,
                              @RequestParam(required = false) String status) {
        List<Task> tasks;
        if (subject != null) {
            tasks = taskService.getTasksBySubject(subject);
        } else if (priority != null) {
            tasks = taskService.getTasksByPriority(priority);
        } else if (status != null) {
            tasks = taskService.getTasksByStatus(status);
        } else {
            tasks = taskService.getAllTasks();
        }
        model.addAttribute("tasks", tasks);
        return "task-list";  // Refers to task-list.html
    }

    // Form for new task
    @GetMapping("/new")
    public String newTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";  // Refers to task-form.html
    }

    // Save or update task
    @PostMapping
    public String saveTask(@ModelAttribute Task task) {
        if (task.getDueDate() == null) {
            task.setDueDate(LocalDate.now());  // Default if not set
        }
        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    // Edit task
    @GetMapping("/edit/{id}")
    public String editTaskForm(@PathVariable Long id, Model model) {
        taskService.getTaskById(id).ifPresent(task -> model.addAttribute("task", task));
        return "task-form";
    }

    // Delete task
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }
}