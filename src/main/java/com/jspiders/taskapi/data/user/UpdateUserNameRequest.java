package com.jspiders.taskapi.data.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateUserNameRequest {
    @NotBlank(message="new email cannot be null")
    private String newName;
    @NotBlank(message="old email cannot be null")
    private String oldName;
    @NotBlank(message=" userID can be null")
    private Long userId;
}
