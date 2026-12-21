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

    // Puts a task at the front of the queue (used by undo)
    public void enqueueFirst(Task task){
        Node newNode=new Node(task);
        newNode.next=head;
        head=newNode;
        if(tail==null){
            tail=newNode;
        }
        size++;
    }

    public Task dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        Task data = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return data;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public int getSize() {
        return size;
    }
}
