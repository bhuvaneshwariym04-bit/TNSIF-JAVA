package org.tnsif.cg.c2tc.collections;

import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) throws InterruptedException {
        Vector<String> users = new Vector<>();
        users.add("Ravi");
        users.add("Priya");
        users.add("Kumari"); // Fixed spelling to match t3 check

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 reading: " + users.get(0));
        });

        Thread t2 = new Thread(() -> {
            users.set(1, "Anitha");
            System.out.println("Thread 2 updated user");
        });

        Thread t3 = new Thread(() -> {
            System.out.println("Thread 3 checking: " + users.contains("Kumari"));
        });

        // Start all threads concurrently
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to finish safely
        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final Vector: " + users);
    }
}
