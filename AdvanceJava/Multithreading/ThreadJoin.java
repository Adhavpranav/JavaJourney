package AdvanceJava.multithreading;

public class ThreadJoin {
    public static void main(String[] args)throws  InterruptedException {
        System.out.println("Main thread started");
        Thread thread = new Thread(()->{
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("interrupted");
            }
            System.out.println("Thread -0 start");
        });
        thread.start();
        thread.join();// main thread waits until thread finish its task... then main thread continues..
//        thread.join(1000); -->it waits 1s for thread to finish its work otherwise main start
        System.out.println("Main thread finished");
    }
}
