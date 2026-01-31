package com.jspiders.taskapi.services.impl;

import com.jspiders.taskapi.data.task.*;
import com.jspiders.taskapi.data.user.AppUser;
import com.jspiders.taskapi.data.user.AppuserRepository;
import com.jspiders.taskapi.error.task.InvalidDescriptionException;
import com.jspiders.taskapi.error.task.InvalidTitleException;
import com.jspiders.taskapi.services.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class TaskServiceImp implements TaskService {
    private final ObjectMapper mapper;
    private final TaskRepository taskRepository;
    private final AppuserRepository appuserRepository;
    // temp database using hashmap
    public HashMap<Long,Task> tasksDb =new  HashMap<>();

    @Override
    public ResponseEntity<Task> createTask(CreateTaskRequest createTaskRequest) {
      log.info("TaskServiceImp createTask(){}",createTaskRequest);
AppUser user= appuserRepository.findById(createTaskRequest.getUserId()).orElseThrow();

Task task=mapper.convertValue(createTaskRequest, Task.class);
task.setAppUser(user);
task.setCreatedAt(String.valueOf(LocalDate.now()));
task.setUpdatedAt(String.valueOf(LocalDate.now()));
 Task savedTask=taskRepository.save(task);













log.info("TaskServiceImp createTask(): TaskCreated ");

        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    @Override
    public ResponseEntity<List<TaskDTO>> getAllTasks() {

 log.info("TaskServiceImp getAllTasks()");
        Collection<Task> tasks = tasksDb.values();
        List<Task> taskList=new ArrayList<>(tasks);
        List<TaskDTO> taskDTOs = new ArrayList<>();

        for (Task task : taskList) {
//            TaskDTO taskDTO = new TaskDTO();
//            taskDTO.setTaskId(task.getTaskId());
//            taskDTO.setDescription(task.getDescription());
//            taskDTO.setStatus(task.getStatus());
//            taskDTO.setTitle(task.getTitle());
//            taskDTOs.add(taskDTO);
         TaskDTO  response=mapper.convertValue(task,TaskDTO.class);
         taskDTOs.add(response);
        }
        return ResponseEntity.status(HttpStatus.OK).body(taskDTOs);
    }


    @Override
    public ResponseEntity<TaskDTO> getTaskById(Long taskId) {
        Task newTask = tasksDb.get(taskId);

        TaskDTO taskDTO = new TaskDTO();
//created at Manually
//taskDTO.setCreatedAt(newTask.getCreatedAt());
//taskDTO.setDescription(newTask.getDescription());
//taskDTO.setTitle(newTask.getTitle());
//taskDTO.setStatus(newTask.getStatus());
//taskDTO.setUpdatedAt(newTask.getUpdatedAt());
//taskDTO.setTaskId(newTask.getTaskId());

// now using Mapper

      TaskDTO response =   mapper.convertValue(newTask,TaskDTO.class);



        System.out.println(" This is TaskServiceImp ---> getTaskById ✅ ");
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Override
    public ResponseEntity<String> updateTask(UpdateTaskRequest updateTaskRequest) {
        return ResponseEntity.status(HttpStatus.OK).body("Task Updated Successfully");
    }

    @Override
    public ResponseEntity<String> deleteTaskById(Long TaskId) {
        return ResponseEntity.status(HttpStatus.OK).body("Task Deleted Successfully");
    }


    public void validateTitle(CreateTaskRequest createTaskRequest) {
        if (createTaskRequest.getTitle() != null && createTaskRequest.getTitle().length() < 3) {
            InvalidTitleException invalidTitleException = new InvalidTitleException("Title length Error");
            throw invalidTitleException;

        }
    }

    public void validateDescription(CreateTaskRequest createTaskRequest) {
        if (createTaskRequest.getDescription() != null && createTaskRequest.getDescription().length() < 3) {
            InvalidDescriptionException invalidDescriptionException =new InvalidDescriptionException("Description length Should be 3");
            throw invalidDescriptionException;

        }
    }

public Long saveTask(CreateTaskRequest createTaskRequest)
{
    Task task=new Task();
    task.setDescription(createTaskRequest.getDescription());
    task.setTitle(createTaskRequest.getTitle());
    task.setCreatedAt(String.valueOf(LocalDate.now()));
    task.setUpdatedAt(String.valueOf(LocalDate.now()));
    task.setStatus(createTaskRequest.getStatus());
    Random random=new Random();
    Long taskId=random.nextLong();
    task.setTaskId(taskId);

    tasksDb.put(taskId,task); //save to database
    return taskId;
}



}