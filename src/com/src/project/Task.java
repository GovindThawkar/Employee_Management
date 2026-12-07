package com.src.project;

public class Task {
    private int taskId;
    private String taskTitle;
    private String taskDescription;
    private String taskStatus;

    public Task(int taskId, String taskTitle, String taskDescription, String taskStatus) {
        this.taskId = taskId;
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.taskStatus = taskStatus;
    }
    public void displayTaskDetails(){
        System.out.println(taskId);
        System.out.println(taskTitle);
        System.out.println(taskDescription);
        System.out.println(taskStatus);

    }

    public int getTaskId() {
        return taskId;
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus){
        this.taskStatus=taskStatus;
    }
}
