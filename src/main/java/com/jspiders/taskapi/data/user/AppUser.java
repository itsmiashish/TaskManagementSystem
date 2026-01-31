package com.jspiders.taskapi.data.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jspiders.taskapi.data.task.Task;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="appuser")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Mysql will create and manage id
    @Column(name="userid",nullable = false,unique = true)
    private Long userId;

    @Column(name="name",nullable = false,length = 45)
    private String name;

    @Column(name="email",nullable = false,length = 50)
    private String email;

    @Column(name="mobile",nullable = false,length = 10)
    private String mobile;

    @Column(name = "password",nullable = false,length = 20)
    private String password;

    @Column(name="isactive",nullable = false)
    private  boolean isActive;


@OneToMany(mappedBy = "appUser")
    private List<Task> taskList;
}
