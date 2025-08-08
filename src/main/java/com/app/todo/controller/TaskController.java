package com.app.todo.controller;

import com.app.todo.models.Task;
import com.app.todo.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    @GetMapping
    public String getTask(Model model){
        List<Task> tasks = taskService.getAllTasks() ;
        model.addAttribute("tasks",tasks) ;
        System.out.println(tasks);
        System.out.println(tasks.get(0).getTitle());
        return "tasks" ;
    }

    @PostMapping
    public String getTask(@RequestParam String title){
        taskService.createTask(title) ;
        return "redirect:/tasks" ;
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id) ;
        return "redirect:/tasks" ;
    }

    @GetMapping("/toggle/{id}")
    public String toggleTask(@PathVariable Long id){
        taskService.toggleTask(id) ;
        return "redirect:/tasks" ;
    }
}
