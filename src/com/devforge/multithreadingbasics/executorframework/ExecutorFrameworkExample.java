package com.devforge.multithreadingbasics.executorframework;

public class ExecutorFrameworkExample {
    //This is a Manual Create thread Example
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
        Thread threads[] = new Thread[9];

        for (int i = 1; i < 10; i++) {
            int finalI = i;
            threads[i - 1] = new Thread(
                    () -> {
                        long result = factorial(finalI);
                        System.out.println("Factorial : " + finalI + " : " + result);
                    }
            );
            threads[i - 1].start();
        }

        //This statement is for we need to finish one thread then only you can execute next
        for(Thread thread: threads){
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }

        System.out.println("Total Time : " + (System.currentTimeMillis() - startTime));


    }


}
