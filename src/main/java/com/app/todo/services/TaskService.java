package com.app.todo.services;

import com.app.todo.models.Task;
import com.app.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository ;
    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository ;
    }
    public List<Task> getAllTasks() {
        return taskRepository.findAll() ;
    }

    public void createTask(String title) {
        Task task = new Task() ;
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task) ;
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTask(Long id) {
        Optional<Task> task = taskRepository.findById(id) ;
        if(task.isPresent()){
            task.get().setCompleted(!task.get().isCompleted());
            taskRepository.save(task.get());
        }
    }
}
