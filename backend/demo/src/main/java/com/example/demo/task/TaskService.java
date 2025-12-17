package com.example.demo.task;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo){
        this.repo=repo;
    }

    public Task createTask(Task task){
        return repo.save(task);
    }

    public List<Task> getAllTaskS(){
        return repo.findAll();
    }

    public Task getTaskById(Long id){
        return repo.findById(id).orElse(null);
    }

    public  void deleteTaskById(Long id){
         repo.deleteById(id);
    }

    public Task updateTask(Long id, Task updatedTask){
        Task existing=repo.findById(id).orElse(null);
        if(existing==null) {
            return null;
        }

        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());

        return repo.save(existing);
    }

}
