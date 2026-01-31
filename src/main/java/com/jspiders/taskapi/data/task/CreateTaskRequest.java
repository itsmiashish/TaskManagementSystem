package com.jspiders.taskapi.data.task;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class CreateTaskRequest {
@Length(min=3, max=45)
@NotBlank(message = "title cannot be empty")
    private String title;
    @Length(min=3, max=45)
    @NotBlank(message = "title cannot be empty")
    private String description;
    @Length(min=3, max=45)
    @NotBlank(message = "description cannot be empty")
    private String status;
    @Length(min=3, max=45)
    @NotBlank(message = "userId Cannot be Empty")
    private Long userId;





}
