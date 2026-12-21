package com.taskscheduler.model;

public class Task {
    private static int idCounter=1;

    private final int id;
    private final String name;
    private final Priority priority;
    private boolean completed;

    public Task(String name, Priority priority){
        this.id=idCounter++;
        this.name=name;
        this.priority=priority;
        this.completed=false;
    }

    public void complete(){
        completed=true;
    }

    public int getId(){
        return id;
    }

    public String getName() {
        return name;
    }

    public Priority getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void reopen() {
        this.completed = false;
    }

    @Override
    public String toString(){
        return "[" + id + "] " + name + " | " + priority + " | " + (completed ? "DONE" : "PENDING");
    }
}
