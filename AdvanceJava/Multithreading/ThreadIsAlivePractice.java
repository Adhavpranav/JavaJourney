package AdvanceJava.multithreading;

public class ThreadIsAlivePractice {
    public static void main(String[] args)throws  InterruptedException {
        Thread t1 = new Thread(()->{
            System.out.println("Thread started");
            try {
                System.out.println(Thread.currentThread().isAlive());//true
                Thread.sleep(2000);
                System.out.println(Thread.currentThread().isAlive());//true
            } catch (InterruptedException e) {
                System.out.println("Thread interrupt error");
            }
        });

        System.out.println(t1.isAlive());//false
        t1.start();
        System.out.println(t1.isAlive());//true
        t1.join();
        System.out.println(t1.isAlive());//false
    }
}
