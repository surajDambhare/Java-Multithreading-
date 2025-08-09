package com.devforge.multithreadingbasics.executorframework;

import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
Cyclic Barrier is used for when we want reuse thread once all threads are reach at barrier.
last thread will the do the work, and then it will reach to barrier then work will complete.
*/

public class CyclicBarrierExample1 {
    public static void main(String[] args) {
        int n = 3;
        ExecutorService executorService = Executors.newFixedThreadPool(n);
        CyclicBarrier barrier = new CyclicBarrier(n);
        executorService.submit(new DependentService2(barrier));
        executorService.submit(new DependentService2(barrier));
        executorService.submit(new DependentService2(barrier));


        System.out.println("Main");
        executorService.shutdown();
    }
}


class DependentService2 implements Callable<String> {
    private final CyclicBarrier barrier;

    public DependentService2(CyclicBarrier barrier) {
        this.barrier = barrier;
    }

    @Override
    public String call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " service started.");
        Thread.sleep(2000);
        System.out.println(Thread.currentThread().getName() + " is waiting at the barrier");
        barrier.await();
        return "ok";
    }
}