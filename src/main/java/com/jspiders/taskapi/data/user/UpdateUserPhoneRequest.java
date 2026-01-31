package com.jspiders.taskapi.data.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateUserPhoneRequest {
    @NotBlank(message="new email cannot be null")
    private String newPhone;
    @NotBlank(message="old email cannot be null")
    private String oldPhone;
    @NotBlank(message=" userID can be null")
    private Long userId;
}
