package com.src.project;

public class Project {
    private int projectId;
    private String projectName;
    private String projectDescription;

    private Task[] tasks;
    private int taskCount;

    public Project(int projectId, String projectName, String projectDescription) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.projectDescription = projectDescription;

        tasks = new Task[20];
        taskCount = 0;

    }

    public void addTask(Task task){
        if(task == null){
            return;
        }
        if (taskCount == tasks.length){
            return;
        }
        if(findTask(task.getTaskId())!=null){
            return;
        }
        tasks[taskCount]=task;
        taskCount++;

        System.out.println(task.getTaskTitle()+" added to"+projectName);

    }
    public void displayProjectDetails(){
        System.out.println("\nProject ID: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Project Description: " + projectDescription);
        System.out.println("Total Tasks: " + taskCount);
    }
    public void displayAllTasks(){
        System.out.println(projectName);
        if(taskCount==0){
            System.out.println("No Task Available");
            return;
        }
        for(int i =0;i< taskCount;i++){
            tasks[i].displayTaskDetails();
        }
    }

    public int getTotalTasks(){
        return taskCount;
    }
    public Task findTask(int taskId){
        for(int i =0;i < taskCount ; i ++){
            if(tasks[i].getTaskId()==taskId){
                return tasks[i];
            }
        }
        return null;
    }
    public int getProjectId(){
        return projectId;
    }
    public String getProjectName(){
        return projectName;
    }
    public String getProjectDescription(){
        return projectDescription;
    }

}
