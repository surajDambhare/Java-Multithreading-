package com.devforge.multithreadingbasics.basics;
//Method 2: Implement Runnable interface
//1. A new class World is created that implements Runnable.
//2. The run method is overridden to define the code that constitutes the new thread.
//3. A Thread object is created by passing an instance of World.
//4. start method is called on the Thread object to initiate the new thread
public class WorldRunnable implements Runnable{
    @Override
    public void run() {  //Running
        for (; ; ){
            System.out.println(Thread.currentThread().getName());
        }
    }
}
