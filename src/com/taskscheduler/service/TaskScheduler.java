package com.taskscheduler.service;

import com.taskscheduler.datastructures.TaskList;
import com.taskscheduler.datastructures.TaskQueue;
import com.taskscheduler.datastructures.TaskStack;
import com.taskscheduler.model.Priority;
import com.taskscheduler.model.Task;

public class TaskScheduler {
    private final TaskQueue pendingTasks;
    private final TaskStack completedTasks;
    private final TaskList allTasks;

    public TaskScheduler(){
        this.pendingTasks=new TaskQueue();
        this.completedTasks= new TaskStack();
        this.allTasks=new TaskList();
    }

    public void addTask(String name,Priority priority){
        Task task=new Task(name,priority);
        pendingTasks.enqueue(task);
        allTasks.add(task);
        System.out.println("Task added: "+task);
    }

    public void processNext(){
        Task task=pendingTasks.dequeue();
        if(task==null){
            System.out.println("No pending tasks.");
            return;
        }
        task.complete();
        completedTasks.push(task);
        System.out.println("Processed: "+task);
    }

    public void undoLast(){
        Task task=completedTasks.pop();
        if(task==null){
            System.out.println("Nothing to undo.");
            return;
        }
        task.reopen();
        pendingTasks.enqueueFirst(task); // back to the front: it is the next task again
        System.out.println("Undo: " + task.getName() + " moved back to pending.");
    }

    public void printPending(){
        System.out.println("--- Pending Tasks ---");
        if(pendingTasks.isEmpty()){
            System.out.println("No pending tasks.");
            return;
        }
        TaskQueue temp=new TaskQueue();
        while(!pendingTasks.isEmpty()){
            Task task=pendingTasks.dequeue();
            System.out.println(task);
            temp.enqueue(task);
        }
        while(!temp.isEmpty()){
            pendingTasks.enqueue(temp.dequeue());
        }
    }

    public void printCompleted() {
        System.out.println("--- Completed Tasks ---");
        if (completedTasks.isEmpty()) {
            System.out.println("No completed tasks.");
            return;
        }

        int size = completedTasks.getSize();
        TaskStack temp = new TaskStack();

        for (int i = 0; i < size; i++) {
            Task task = completedTasks.pop();
            System.out.println(task);
            temp.push(task);
        }

        for (int i = 0; i < size; i++) {
            completedTasks.push(temp.pop());
        }
    }

    public void printAll(){
        System.out.println("--- All Tasks ---");
        allTasks.printAll();
    }
}
