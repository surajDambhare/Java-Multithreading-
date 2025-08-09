package com.devforge.multithreadingbasics.basics;

//Method 1: extend the Thread class
//A new class World is created that extends Thread.
//The run method is overridden to define the code that constitutes the new thread.
//start method is called to initiate the new thread.

public class WorldThread extends Thread{
    @Override
    public void run() {
        for (; ; ){
            System.out.println(Thread.currentThread().getName());
        }
    }
}
