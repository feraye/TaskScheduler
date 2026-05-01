package com.taskscheduler.datastructures;

import com.taskscheduler.model.Task;

public class TaskList {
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

    public TaskList(){
        this.head=null;
        this.size=0;
    }

    public void add(Task task){
        Node newNode=new Node(task);
        if(head==null){
            head=newNode;
        }
        else{
            Node current=head;
            while(current.next!=null){
                current=current.next;
            }
            current.next=newNode;

        }
        size++;
    }


    public void printAll(){
        if(head==null){
            System.out.println("No tasks.");
            return;
        }
        Node current=head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }

    public int getSize() {
        return size;
    }
}
