package com.jspiders.taskapi.data.user;

import lombok.Data;

@Data
public class AppUserDTO {
    private String name;
    private String email;
    private String mobile;
        private  boolean isActive;

}
