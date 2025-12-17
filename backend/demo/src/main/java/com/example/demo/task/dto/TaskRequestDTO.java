package com.example.demo.task.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TaskRequestDTO {

    @NotBlank(message="Title can not be empty")
    @Size(min=3,message = "Title must be at least 3 char")
    private String title;

    @NotBlank(message = "Description can not be empty")
    private String description;

    //getter & setters

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


}
