package com.devforge.multithreadingbasics.executorframework;

import java.util.concurrent.*;
/*
What is CountDownLatch?
CountDownLatch is a part of the java.util.concurrent package and was introduced in Java 5. It is used to synchronize
one or more threads by allowing them to wait for a certain condition to be met before proceeding. The condition is
defined by a count, which represents the number of events or operations that must occur before the waiting threads
can continue.


Key Features of CountDownLatch
Initialization with a Count: CountDownLatch is initialized with a specific count, which represents the number of events to wait for.
Countdown Mechanism: Each event that occurs decrements the count by one.
Waiting for Completion: Threads can wait for the count to reach zero, meaning all events have occurred.
One-Time Use: CountDownLatch cannot be reset; it is a one-time use synchronization aid.

When to Use CountDownLatch?
CountDownLatch is particularly useful in scenarios where you need to wait for a set of operations to complete before proceeding.

Here are some common use cases:

Starting Multiple Threads at the Same Time: Ensure multiple threads start running at the same time.

Waiting for Multiple Threads to Complete: Wait for several threads to finish their tasks before proceeding.

Splitting a Task into Subtasks: Divide a task into subtasks and wait for all subtasks to complete.

Simulating Complex Scenarios in Testing: Simulate real-world scenarios in testing environments by coordinating thread execution

How to Use CountDownLatch?
Using CountDownLatch involves a few key steps:

Initialize the Latch: Create an instance of CountDownLatch with a specified count.

Countdown Events: Decrement the count each time an event occurs using the countDown() method.

Await Completion: Use the await() method to block the current thread until the count reaches zero.


*/
public class CountDownLatchExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        int numberOfServices = 3;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);
//        We can create multiple thread using countDown use it finish this job rather than the use of future to create service then write the get(). finish there job. it will take time then we can use countDownLatch
//        Future<String> submit1 = executorService.submit(new DependentService());
//        Future<String> submit2 = executorService.submit(new DependentService());
//        Future<String> submit3 = executorService.submit(new DependentService());
//
//        submit1.get();
//        submit2.get();
//        submit3.get();
        CountDownLatch latch = new CountDownLatch(numberOfServices);
        executorService.submit(new DependentService(latch));
        executorService.submit(new DependentService(latch));
        executorService.submit(new DependentService(latch));

        //Once CountDown reach to zero it will return the value
        latch.await();

        System.out.println("Main is executed...");

        executorService.shutdown();

        executorService.shutdown();

    }
}

class DependentService implements Callable<String> {
    private final CountDownLatch latch;
    public DependentService(CountDownLatch latch) {
        this.latch = latch;
    }
    @Override
    public String call() throws Exception {
        try {
            System.out.println(Thread.currentThread().getName() + " service started.");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {
            latch.countDown();
        }
        return "ok";
    }
}