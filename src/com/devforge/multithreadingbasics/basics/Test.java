package com.devforge.multithreadingbasics.basics;

/*To create a new thread in Java, you can either extend the Thread class or
implement the Runnable interface.

Thread Lifecycle
The lifecycle of a thread in Java consists of several states, which a thread can move through during its execution.

New: A thread is in this state when it is created but not yet started.
Runnable: After the start method is called, the thread becomes runnable. It’s ready to run and is waiting for CPU time.
Running: The thread is in this state when it is executing.
Blocked/Waiting: A thread is in this state when it is waiting for a resource or for another thread to perform an action.
Terminated: A thread is in this state when it has finished executing.

*/


public class Test {
    public static void main(String[] args) {
        //To initiate the thread: Step I: Create the object of thread class\
//        WorldThread worldThread = new WorldThread();
//        //To start the thread
//        worldThread.start();
//        //If we write two therad with infinite loop second loop will not reachable
//        for( ; ; ){
//            //This will give us current thread name
//            System.out.println(Thread.currentThread().getName());
//        }


        //Execute Thread using Runnable interaface
        WorldRunnable worldRunnable = new WorldRunnable();  //New State
        Thread t1  = new Thread(worldRunnable);
        t1.start(); //Runnable State

          for( ; ; ){
              //This will give us current thread name
              System.out.println(Thread.currentThread().getName());
          }
    }
}
