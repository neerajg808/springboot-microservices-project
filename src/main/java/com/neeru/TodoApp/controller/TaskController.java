package com.neeru.TodoApp.controller;

import com.neeru.TodoApp.dto.TaskDto;
import com.neeru.TodoApp.service.TaskService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


//@RestController
@RestController
@RequestMapping("/api/v1/task")

public class TaskController {

    private TaskService taskService;

    @RequestMapping("/get")
    public List<TaskDto> getTask(){
        return taskService.getAll();
    }

    @RequestMapping("/create")
    public String createTask(){
     return "Task created";

    }

    @RequestMapping("/update")
    public String updateTask(){
        return "Task updated";
    }


    @RequestMapping("/getById")
    public TaskDto getTaskById(){
        return (TaskDto) taskService.getTaskById(1);
    }
}

