package com.taskscheduler.datastructures;
import com.taskscheduler.model.Task;

public class TaskQueue {
    private Node head;
    private Node tail;
    private int size;

    private static class Node{
        Task data;
        Node next;

        Node(Task data){
            this.data=data;
            this.next=null;
        }
    }


    public TaskQueue(){
        this.head=null;
        this.tail=null;
        this.size=0;
    }

    public void enqueue(Task task){
        Node newNode=new Node(task);
        if(tail==null){
            head=newNode;
            tail=newNode;
        }
        else{
            tail.next=newNode;
            tail=newNode;
        }
        size++;
    }

    public Task dequeue(){
        if(isEmpty()) return null;
        return head.data;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public int getSize() {
        return size;
    }
}
