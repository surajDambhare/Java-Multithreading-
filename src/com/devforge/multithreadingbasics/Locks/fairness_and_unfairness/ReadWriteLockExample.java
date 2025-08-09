package com.devforge.multithreadingbasics.Locks.fairness_and_unfairness;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/*
Read Write Lock
A Read-Write Lock is a concurrency control mechanism that allows multiple threads to read shared data simultaneously
while restricting write access to a single thread at a time. This lock type, provided by the ReentrantReadWriteLock
class in Java, optimizes performance in scenarios with frequent read operations and infrequent writes. Multiple readers
can acquire the read lock without blocking each other, but when a thread needs to write, it must acquire the write lock,
ensuring exclusive access. This prevents data inconsistency while improving read efficiency compared to traditional locks,
which block all access during write operations

*/
public class ReadWriteLockExample {
    private int count = 0;

    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    private final Lock readLock = lock.readLock();

    private final Lock writeLock = lock.writeLock();

    public void increment() {
        writeLock.lock();
        try {
            count++;
        }
//           Thread.sleep(50);
//        }catch (InterruptedException e){
//            Thread.currentThread().getName();
//        }
        finally {
            writeLock.unlock();
        }
    }

    public int getCount() {
        readLock.lock();
        try {
            return count;
        } finally {
            readLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteLockExample counter = new ReadWriteLockExample();

        Runnable readTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println(Thread.currentThread().getName() + " read : " + counter.getCount());
                }
            }
        };

        Runnable writeTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    counter.increment();
                    System.out.println(Thread.currentThread().getName() + " Incremented!");
                }
            }
        };

        Thread writeThread = new Thread(writeTask);
        Thread readThread = new Thread(readTask);
        Thread readThread2 = new Thread(readTask);

        writeThread.start();
        readThread.start();
        readThread2.start();

        writeThread.join();
        readThread.join();
        readThread2.join();

        System.out.println("Final Count: " + counter.getCount());


    }
}
