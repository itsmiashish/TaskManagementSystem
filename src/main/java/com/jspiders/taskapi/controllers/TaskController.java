package com.jspiders.taskapi.controllers;

import com.jspiders.taskapi.data.task.*;
import com.jspiders.taskapi.services.TaskService;
import com.mysql.cj.log.Log;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/task")
@Slf4j
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody  CreateTaskRequest createTaskRequest)
    {
        log.info("TaskController:createTask(): createTask() ");
        ResponseEntity<Task> response = taskService.createTask(createTaskRequest);
        return response;
    }

    @GetMapping
    public ResponseEntity<List<TaskDTO>> getAllTasks()
    {
        System.out.println(" this is TaskController --> getAllTasks()");
        ResponseEntity<List<TaskDTO>> response = taskService.getAllTasks();
        return response;
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskDTO> getTaskById(@PathVariable Long taskId)
    {
        System.out.println(" this is TaskController --> getTaskById()");
        ResponseEntity<TaskDTO> response = taskService.getTaskById(taskId);
        return response;
    }


    @PutMapping
    public   ResponseEntity<String> updateTask(UpdateTaskRequest updateTaskRequest)
    {
        System.out.println(" This is TaskController --> updateTask()");
        ResponseEntity<String> response=taskService.updateTask(updateTaskRequest);
        return response;
    }

    @DeleteMapping
    public   ResponseEntity<String> deleteTaskById(Long taskId)
    {
        System.out.println(" this is TaskController --> deleteTaskById()");
        ResponseEntity<String> response=taskService.deleteTaskById(taskId);
        return response;
    }
}
