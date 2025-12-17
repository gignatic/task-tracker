package com.example.demo.task;


import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final  TaskService service;

    public  TaskController(TaskService service){
        this.service=service;
    }

    @PostMapping
    public Task createTask(@RequestBody Task task){
        return service.createTask(task);
    }

    @GetMapping
    public List<Task> getTask(){
        return service.getAllTaskS();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable long id){
        return service.getTaskById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTaskById(@PathVariable long id){
        service.deleteTaskById(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable long id,@RequestBody Task task){
       return service.updateTask(id,task);
    }



}
