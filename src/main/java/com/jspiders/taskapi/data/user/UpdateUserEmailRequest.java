package com.jspiders.taskapi.data.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateUserEmailRequest {
    @NotBlank(message="new email cannot be null")
    private String newEmail;
    @NotBlank(message="old email cannot be null")
    private String oldEmail;
    @NotBlank(message=" userID can be null")
    private Long userId;
}
