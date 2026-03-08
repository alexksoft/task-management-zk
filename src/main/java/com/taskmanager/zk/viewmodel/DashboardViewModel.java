package com.taskmanager.zk.viewmodel;

import com.taskmanager.zk.model.Task;
import com.taskmanager.zk.service.ApiService;
import org.zkoss.bind.annotation.*;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.annotation.VariableResolver;
import org.zkoss.zk.ui.select.annotation.WireVariable;
import org.zkoss.zul.Messagebox;

import java.time.LocalDate;
import java.util.List;

@VariableResolver(org.zkoss.zkplus.spring.DelegatingVariableResolver.class)
public class DashboardViewModel {
    
    @WireVariable
    private ApiService apiService;
    
    private List<Task> tasks;
    private Task selectedTask;
    private Task editTask = new Task();
    private boolean showForm = false;
    private String aiQuery = "";
    private String aiResponse = "";

    @Init
    public void init() {
        if (apiService.getToken() == null) {
            Executions.sendRedirect("index.zul");
            return;
        }
        loadTasks();
    }

    @Command
    @NotifyChange({"tasks", "selectedTask"})
    public void loadTasks() {
        try {
            tasks = apiService.getTasks();
        } catch (Exception e) {
            Messagebox.show("Failed to load tasks", "Error", Messagebox.OK, Messagebox.ERROR);
        }
    }

    @Command
    @NotifyChange({"showForm", "editTask"})
    public void newTask() {
        editTask = new Task();
        editTask.setStatus("PENDING");
        editTask.setDueDate(LocalDate.now().toString());
        showForm = true;
    }

    @Command
    @NotifyChange({"showForm", "editTask"})
    public void editTask(@BindingParam("task") Task task) {
        editTask = new Task();
        editTask.setId(task.getId());
        editTask.setTitle(task.getTitle());
        editTask.setDescription(task.getDescription());
        editTask.setDueDate(task.getDueDate());
        editTask.setStatus(task.getStatus());
        showForm = true;
    }

    @Command
    @NotifyChange({"tasks", "showForm"})
    public void saveTask() {
        try {
            if (editTask.getId() == null) {
                apiService.createTask(editTask);
            } else {
                apiService.updateTask(editTask.getId(), editTask);
            }
            loadTasks();
            showForm = false;
        } catch (Exception e) {
            Messagebox.show("Failed to save task", "Error", Messagebox.OK, Messagebox.ERROR);
        }
    }

    @Command
    @NotifyChange("showForm")
    public void cancelEdit() {
        showForm = false;
    }

    @Command
    @NotifyChange("tasks")
    public void deleteTask(@BindingParam("task") Task task) {
        Messagebox.show("Delete this task?", "Confirm", Messagebox.OK | Messagebox.CANCEL, Messagebox.QUESTION,
            event -> {
                if (Messagebox.ON_OK.equals(event.getName())) {
                    try {
                        apiService.deleteTask(task.getId());
                        loadTasks();
                    } catch (Exception e) {
                        Messagebox.show("Failed to delete task", "Error", Messagebox.OK, Messagebox.ERROR);
                    }
                }
            });
    }

    @Command
    @NotifyChange("aiResponse")
    public void askAI() {
        if (aiQuery == null || aiQuery.trim().isEmpty()) return;
        
        String q = aiQuery.toLowerCase();
        if (q.contains("overdue")) {
            long count = tasks.stream().filter(t -> 
                LocalDate.parse(t.getDueDate()).isBefore(LocalDate.now()) && 
                !"COMPLETED".equals(t.getStatus())).count();
            aiResponse = count + " overdue tasks";
        } else if (q.contains("completed")) {
            long count = tasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count();
            aiResponse = count + " completed tasks";
        } else if (q.contains("pending")) {
            long count = tasks.stream().filter(t -> "PENDING".equals(t.getStatus())).count();
            aiResponse = count + " pending tasks";
        } else if (q.contains("total")) {
            aiResponse = tasks.size() + " total tasks";
        } else if (q.contains("database") || q.contains("structure")) {
            aiResponse = "Database: Users (id, name, email, password) and Tasks (id, title, description, dueDate, status)";
        } else if (q.contains("api") || q.contains("endpoint")) {
            aiResponse = "API Endpoints: POST /api/auth/login, POST /api/auth/register, GET/POST/PUT/DELETE /api/tasks";
        } else {
            aiResponse = "I can help with: task counts, overdue tasks, database structure, API endpoints";
        }
    }

    @Command
    public void logout() {
        Executions.sendRedirect("index.zul");
    }

    public int getTotalTasks() { return tasks != null ? tasks.size() : 0; }
    public int getCompletedTasks() { return tasks != null ? (int) tasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count() : 0; }
    public int getPendingTasks() { return tasks != null ? (int) tasks.stream().filter(t -> "PENDING".equals(t.getStatus())).count() : 0; }
    public int getOverdueTasks() { 
        return tasks != null ? (int) tasks.stream().filter(t -> 
            LocalDate.parse(t.getDueDate()).isBefore(LocalDate.now()) && 
            !"COMPLETED".equals(t.getStatus())).count() : 0;
    }

    public List<Task> getTasks() { return tasks; }
    public Task getSelectedTask() { return selectedTask; }
    public void setSelectedTask(Task selectedTask) { this.selectedTask = selectedTask; }
    public Task getEditTask() { return editTask; }
    public void setEditTask(Task editTask) { this.editTask = editTask; }
    public boolean isShowForm() { return showForm; }
    public String getAiQuery() { return aiQuery; }
    public void setAiQuery(String aiQuery) { this.aiQuery = aiQuery; }
    public String getAiResponse() { return aiResponse; }
}
