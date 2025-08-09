package com.devforge.multithreadingbasics.basics;
/* Thread Lifecycle
The lifecycle of a thread in Java consists of several states, which a thread can move through during its execution.

New: A thread is in this state when it is created but not yet started.
Runnable: After the start method is called, the thread becomes runnable. It’s ready to run and is waiting for CPU time.
Running: The thread is in this state when it is executing.
Blocked/Waiting: A thread is in this state when it is waiting for a resource or for another thread to perform an action.
Terminated: A thread is in this state when it has finished executing.


Thread VS Runnable Interface
When to use Runnable?
if one class is extends with another. then we need to create the thread class that time we need to use the Runnable interface.
otherwise we can create thread using both.
class A extends B implements Runnable{}
class B{}

Runnable vs Thread
Use Runnable when you want to separate the task from the thread, allowing the class to extend another class if needed. Extend Thread if you need to override
Thread methods or if the task inherently requires direct control over the thread itself, though this limits inheritance.
 */
public class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("Running");

        try {
            //We are stopping or waiting this thread for few seconds.
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        //New: A thread is in this state when it is created but not yet started.
        MyThread myThread = new MyThread();
        System.out.println(myThread.getState());

        //Runnable: After the start method is called, the thread becomes runnable. It’s ready to run and is waiting for CPU time.
        myThread.start();
        System.out.println(myThread.getState());
        //Currently in Thread class implements Runnable interface ->
        // RUNNING STATE IS NOT DEFINE IN THREAD CLASS IN ENUM STATE THAT'S WHY OUTPUT SHOWING RUNNABLE STATE
        //In the background main thread is running
        // System.out.println(Thread.currentThread().getState());

        //we are trying to sleep main thread of few seconds
        //if we are directly taking main thread to sleep it will throw InterruptedException time we can use throws InterrruptedException on method level
        //System.out.println("Stop for few seconds main thread");
        Thread.sleep(1000);

        //For 1 second it was stop then it is in running state means Runnable
        System.out.println(Thread.currentThread().getName()+ " -> " + Thread.currentThread().getState());

       // Blocked/Waiting: A thread is in this state when it is waiting for a resource or for another thread to perform an action.
        System.out.println(myThread.getState());

        //Here main thread is waiting for myThread to complete his execution once completed myThread execution it will terminated
        myThread.join();
        System.out.println(myThread.getState());


    }
}
