package com.taskscheduler.datastructures;


public class LinkedList {
    private Node head;
    private int size;

    public LinkedList(){
        this.head=null;
        this.size=0;
    }

    public void addFirst(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
        size++;
    }

    public void addLast(int data){
        Node newNode=new Node(data);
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

    public void removeFirst(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        head=head.next;
        size--;
    }

    public void print(){
        Node current=head;
        while(current!=null){
            System.out.print(current.data+"->");
            current=current.next;
        }
        System.out.println("null");
    }

    public int getSize(){
        return size;
    }

    public Node getHead() {
        return head;
    }
}

