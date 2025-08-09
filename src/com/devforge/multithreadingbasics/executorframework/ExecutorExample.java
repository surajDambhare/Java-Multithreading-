package com.devforge.multithreadingbasics.executorframework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
/*
 ExecutorService executor = Executors.newFixedThreadPool(9);
 Using above statement we can create multiple threads pool. we utilize the threads to complete the work and also resue the thread.
 Using Executor Framework we don't need to create the manual thread. this automatically create thread when need the thread.
 using executor.shutdown() ->  we can shutdown the active threads.
 Using executor.awaitTermination(10, TimeUnit.SECONDS); -> This statement will execute the statements after thread completed there works.


https://leetcode.com/discuss/post/6939921/amazon-sde-intern-oa-problems-by-teja_14-muwf/
*/
public class ExecutorExample {

    private static long factorial(int n) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }


    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(9);

        for (int i = 1; i < 10; i++) {
            int finalI = i;
            executor.submit(
                    () -> {
                        long result = factorial(finalI);
                        System.out.println("Factorial : " + finalI + " : " + result);
                    }
            );
        }

        executor.shutdown();

        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Total Time : " + (System.currentTimeMillis() - startTime));
    }
}
