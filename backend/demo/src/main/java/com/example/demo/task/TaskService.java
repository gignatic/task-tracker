package com.example.demo.task;

import com.example.demo.task.dto.TaskRequestDTO;
import com.example.demo.task.dto.TaskResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;
    public TaskService(TaskRepository repo){
        this.repo=repo;
    }

//    Client JSON bhejta hai → DTO me aata hai →
//    Service Entity banati hai → DB me save hota hai →
//    DB se data aata hai → Response DTO ban ke client ko jaata hai

    public TaskResponseDTO createTask(TaskRequestDTO dto){
        Task task=new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());

//        Function pehle DB me data save karta hai, phir us
//        saved data se response DTO bana ke return karta hai —
//        return aate hi function end ho jaata hai.

        Task saved=repo.save(task);

        return  new TaskResponseDTO(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription()
        );
    }

    public List<TaskResponseDTO> getAllTask(){
        return repo.findAll()
                .stream()
                .map(t-> new TaskResponseDTO(
                        t.getId(),
                        t.getTitle(),
                        t.getDescription()
                ))
                .toList();
    }



    //Entity based code-> Now updating to DTO BASED

//    private final TaskRepository repo;
//


//    public Task createTask(Task task){
//        return repo.save(task);
//    }
//
//    public List<Task> getAllTaskS(){
//        return repo.findAll();
//    }
//
//    public Task getTaskById(Long id){
//        return repo.findById(id).orElse(null);
//    }
//
//    public  void deleteTaskById(Long id){
//         repo.deleteById(id);
//    }
//
//    public Task updateTask(Long id, Task updatedTask){
//        Task existing=repo.findById(id).orElse(null);
//        if(existing==null) {
//            return null;
//        }
//
//        existing.setTitle(updatedTask.getTitle());
//        existing.setDescription(updatedTask.getDescription());
//
//        return repo.save(existing);
//    }

}
