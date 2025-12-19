package com.example.demo.task;


import com.example.demo.task.dto.*;
import jakarta.validation.Valid;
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

    @GetMapping
    public List<TaskResponseDTO> getTask(){
        return  service.getAllTask();
    }

    //@Valid controller me hota hai kyunki Spring request ko service me bhejne se
    // pehle hi DTO create aur validate karta hai.
    // Invalid data service tak pahunchta hi nahi.
    @PostMapping
    public TaskResponseDTO createTask(@Valid @RequestBody TaskRequestDTO dto){
        return  service.createTask(dto);
    }

    //old Version -> GET & POST
//    @PostMapping
//    public Task createTask(@RequestBody Task task){
//        return service.createTask(task);
//    }
//
//    @GetMapping
//    public List<Task> getTask(){
//        return service.getAllTaskS();
//    }


    //currectly out of USE -> Due to dto changes

//    @GetMapping("/{id}")
//    public Task getTaskById(@PathVariable long id){
//        return service.getTaskById(id);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteTaskById(@PathVariable long id){
//        service.deleteTaskById(id);
//    }
//
//    @PutMapping("/{id}")
//    public Task updateTask(@PathVariable long id,@RequestBody Task task){
//       return service.updateTask(id,task);
//    }
//


}
