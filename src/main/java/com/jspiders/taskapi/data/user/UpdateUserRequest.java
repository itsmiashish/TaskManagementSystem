package com.jspiders.taskapi.data.user;

import lombok.Data;

@Data
public class UpdateUserRequest {
    private String name;
    private String email;
    private String mobile;
    private String password;
}
