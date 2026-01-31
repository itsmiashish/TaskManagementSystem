package com.jspiders.taskapi.data.task;

import lombok.Data;

@Data
public class UpdateTaskRequest {
    private Long taskId;
    private String Title;
    private String Description;
    private String status;
}
