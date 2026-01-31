package com.jspiders.taskapi.services;

import com.jspiders.taskapi.data.task.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface TaskService {
    ResponseEntity<Task> createTask(CreateTaskRequest createTaskRequest);
    ResponseEntity<List<TaskDTO>> getAllTasks();
    ResponseEntity<TaskDTO> getTaskById(Long TaskId);
    ResponseEntity<String> updateTask(UpdateTaskRequest updateTaskRequest);
    ResponseEntity<String> deleteTaskById(Long TaskId);
}
