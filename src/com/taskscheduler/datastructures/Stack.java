package com.taskscheduler.datastructures;

public class Stack {
    private LinkedList list;


    public Stack(){
        this.list=new LinkedList();
    }


    public void push(int data){
        list.addFirst(data);

    }

    public void pop(){
        list.removeFirst();
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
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

