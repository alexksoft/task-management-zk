package com.taskmanager.zk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class TaskManagementZkApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaskManagementZkApplication.class, args);
    }
}
