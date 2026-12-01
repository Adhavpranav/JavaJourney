package AdvanceJava.multithreading;

public class ThreadInterrupted {
    public static void main(String[] args) {
        Thread.currentThread().interrupt();
        System.out.println(Thread.currentThread().isInterrupted());//--> true
        System.out.println(Thread.interrupted());//--> true
        System.out.println(Thread.currentThread().isInterrupted());//--> false
    }
}
