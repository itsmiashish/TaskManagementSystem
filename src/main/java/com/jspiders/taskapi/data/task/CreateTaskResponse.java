package com.jspiders.taskapi.data.task;

import lombok.Data;

@Data
public class CreateTaskResponse {

    private Long taskId;

    private String title;
    private String status;


}
