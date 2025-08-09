package com.devforge.multithreadingbasics.basics;

/*
Thread methods
start( ): Begins the execution of the thread. The Java Virtual Machine (JVM) calls the run() method of the thread.

run( ): The entry point for the thread. When the thread is started, the run() method is invoked. If the thread was
created using a class that implements Runnable, the run() method will execute the run() method of that Runnable object.

sleep(long millis): Causes the currently executing thread to sleep (temporarily cease execution) for the specified number
of milliseconds.

join( ): Waits for this thread to die. When one thread calls the join() method of another thread, it pauses the execution
of the current thread until the thread being joined has completed its execution.

setPriority(int newPriority): Changes the priority of the thread. The priority is a value between Thread.MIN_PRIORITY (1)
and Thread.MAX_PRIORITY (10).
*/

public class MyThreadMethods extends Thread{
   //To set the name for thread
    public MyThreadMethods(String name){
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Thread is Running");
        for (int i = 0; i < 5; i++){
            for (int j = 0; j < 100000; j++){
                System.out.println(Thread.currentThread().getName() + "- Priority: " + Thread.currentThread().getPriority() + " Count: " + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static void main(String[] args) {
       MyThreadMethods low = new MyThreadMethods("Low Priority Thread");
       MyThreadMethods medium = new MyThreadMethods("Medium Priority Thread");
       MyThreadMethods high = new MyThreadMethods("High Priority Thread");

       low.setPriority(Thread.MIN_PRIORITY);
       medium.setPriority(Thread.NORM_PRIORITY);
       high.setPriority(Thread.MAX_PRIORITY);

       low.start();
       medium.start();
       high.start();

    }
}
