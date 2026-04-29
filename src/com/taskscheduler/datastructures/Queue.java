package com.taskscheduler.datastructures;

public class Queue {
    private LinkedList list;

    public Queue(){
        this.list=new LinkedList();
    }



    public void enqueue(int data){
        list.addLast(data);
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        list.removeFirst();
    }
    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return list.getHead().data;
    }

    public boolean isEmpty(){
        return list.getSize()==0;
    }

    public int getSize(){
        return list.getSize();
    }
    public void print() {
        list.print();
    }
}

