package com.jspiders.taskapi.data.task;

import com.jspiders.taskapi.data.user.AppUser;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="task")
public class Task {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private  Long taskId;
    @Column( name="title", nullable = false)
    private String title;
    @Column(name="description",nullable = false)
    private String description;
    @Column(name="status",nullable = false)
    private String status;
    @Column(name="createdAt",nullable = false)
    private String createdAt;
    @Column(name="updatedAt",nullable = false)
    private String updatedAt;
    @ManyToOne()
    @JoinColumn(name="userId")
    private AppUser appUser;


}
