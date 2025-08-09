package com.devforge.multithreadingbasics.threadcommunication;
/*
In multithreading environment thread often need to communicate and coordinate with each other to
accomplish a task.

Without proper communication mechanisms, threads might end up in efficient busy-waiting states, leading
to wastage of CPU resources and potential deadlocks.

Thread Safe Meaning:
If we are accessing object/block of code that we are not getting unexpected result or behaviour from that object/block of code it is means thread safe.

For object/block of code -> multiple threads accessing it but result of that object is not changing and its behaviour is same it is known as thread safe.

Thread Pool -> Collection of Pre-initialized threads.
Advantages:
1. Resource Management
2. Response Time
3. Control Over Thread Count

Manually Creating Thread Disadvantages:
Disadvantages:
Manual Thread Management
Resource Management
Scalability
Thread Reuse
Error Handling

*/


import java.util.function.Consumer;

class SharedResource{
    private int data;
    private boolean hasData;

    public synchronized void produce(int value){
        while (hasData){
            try{
                wait();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }

        data = value;
        hasData = true;
        System.out.println("Produced: " + value);
        notify();
    }

    public synchronized int consume(){
        while(!hasData){
            try{
                wait();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        hasData = false;
        System.out.println("Consumed: " + data);
        notify();
        return data;
    }
}

class Produce implements Runnable{
    private SharedResource resource;

    public Produce(SharedResource resource){
        this.resource = resource;
    }

    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
          resource.produce(i);
        }
    }
}

class Consume implements Runnable{
    private SharedResource resource;

    public Consume(SharedResource resource){
        this.resource = resource;
    }

    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
           int value = resource.consume();
        }
    }
}
public class ThreadCommunicationExample {

    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        Thread producerThread = new Thread(new Produce(resource));
        Thread consumerThread = new Thread(new Consume(resource));

        producerThread.start();
        consumerThread.start();
    }

}
