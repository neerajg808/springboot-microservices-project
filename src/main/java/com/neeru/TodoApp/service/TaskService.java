package com.neeru.TodoApp.service;

import com.neeru.TodoApp.dto.TaskDto;
import com.neeru.TodoApp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
public class TaskService {
        @Autowired
    List<TaskDto> taskService = new ArrayList<>();
public TaskService(){
        TaskDto taskDto = new TaskDto();
        taskDto.setCategory("personnel");
        taskDto.setId(1);
        taskDto.setShotDesc("Todo List of Personnel Task");
        taskDto.setTitle("Todo List");

        TaskDto taskDto1 = new TaskDto();
        taskDto1.setId(2);
        taskDto1.setCategory("Public");
        taskDto1.setTitle("Todo List 2");
        taskDto1.setShotDesc("Todo List of Public Task");
        taskService.add(taskDto);
        taskService.add(taskDto1);

}
public List<TaskDto> getAll(){
    return taskService;
}

        public TaskDto getTaskById(long taskId) {
                return taskService.stream()
                        .filter(taskService -> taskService.getId() == taskId)
                        .findFirst()
                        .orElseThrow(() -> new RuntimeException("Task not found"));
        }

}
