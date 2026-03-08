package com.taskmanager.zk.model;

import lombok.Data;

@Data
public class Task {
    private Long id;
    private String title;
    private String description;
    private String dueDate;
    private String status;
}
