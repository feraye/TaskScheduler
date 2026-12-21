package com.taskscheduler.datastructures;

import com.taskscheduler.model.Task;

public class TaskStack {
    private Node head;
    private int size;

    private static class Node{
        Task data;
        Node next;

        Node(Task data){
            this.data=data;
            this.next=null;
        }
    }

    public TaskStack(){
        this.head=null;
        this.size=0;
    }

    public void push(Task task){
        Node newNode=new Node(task);
        newNode.next=head;
        head=newNode;
        size++;
    }

    public Task pop(){
        if(isEmpty()) return null;
        Task data=head.data;
        head=head.next;
        size--;
        return data;
    }

    public Task peek(){
        if(isEmpty()){
            System.out.println("Task stack is empty");
            return null;
        }
        return head.data;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public int getSize() {
        return size;
    }
}
