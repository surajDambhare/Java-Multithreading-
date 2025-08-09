package com.devforge.multithreadingbasics.Locks.fairness_and_unfairness;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*
Fairness of Locks
Fairness in the context of locks refers to the order in which threads acquire a lock. A fair lock ensures that threads
acquire the lock in the order they requested it, preventing thread starvation. With a fair lock, if multiple threads
are waiting, the longest-waiting thread is granted the lock next. However, fairness can lead to lower throughput due
to the overhead of maintaining the order. Non-fair locks, in contrast, allow threads to “cut in line,” potentially
offering better performance but at the risk of some threads waiting indefinitely if others frequently acquire the lock.
*/
public class FairnessExample {
    //We are invoking fairness
    private final Lock lock = new ReentrantLock(true);

    public void accessResource(){
        lock.lock();

        try{
            System.out.println(Thread.currentThread().getName() + " acquired the lock.");
            Thread.sleep(1000);
        }catch (Exception e){
            Thread.currentThread().interrupt();
        }finally {
            System.out.println(Thread.currentThread().getName() +" release the lock");
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        FairnessExample fairnessExample = new FairnessExample();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                fairnessExample.accessResource();
            }
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");
        Thread t3 = new Thread(task, "Thread 3");

//        t1.start();
//        t2.start();
//        t3.start();

        //if we need to execute thread like first second third in order
        try{
            t1.start();
            Thread.sleep(50);
            t2.start();
            Thread.sleep(50);
            t3.start();
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }
}
