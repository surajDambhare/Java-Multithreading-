package com.devforge.multithreadingbasics.synchronization;
/*
Intrinsic Lock -> These are built into every object in java. you don't see them, but they're there.
When you use a synchornized keyword, you're using these automatic locks.

Explicit Lock:
These are more advanced  looks can control yourself using the Lock class from java.util.concurrent.locks
you explicitly say when to lock and unlock, giving you more control over how and when people can write
in the notebook.
*/

public class Counter {
   private int count = 0;


   public synchronized void increment(){
       count++;
   }

   public int getCount(){
       return count;
   }
}

//The output of the code is not 2000 because the increment method in the Counter class is not synchronized.
// This results in a race condition when both threads try to increment the count variable concurrently.Without synchronization,
// one thread might read the value of count before the other thread has finished writing its incremented value. This can lead
// to both threads reading the same value, incrementing it, and writing it back, effectively losing one of the increments.

//We can fix this by using synchronized keyword

//Disadvantages of Synchronized
//1. Unfairness
//2. blocking
//3.interruptibility
//4. Read/write Lock

/*
class Counter {
    private int count = 0; // shared resource

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

By synchronizing the increment method, you ensure that only one thread can execute this method at a time,
which prevents the race condition. With this change, the output will consistently be 2000.

When multiple thread working shared component then it will create race condition to handle it we need to use synchronized keyword in critical contions.

after adding synchronized keyword in critical condition it is known mutual exclusion.



*/