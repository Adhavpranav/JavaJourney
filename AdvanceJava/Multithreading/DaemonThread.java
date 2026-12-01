package AdvanceJava.multithreading;

public class DaemonThread {
    public static void main(String[] args) {

        System.out.println("Main thread started");

        Thread t1 = new Thread(()->{
            System.out.println("Daemon thread started");
            try{
                Thread.sleep(2000);
                System.out.println("Daemon thread finished");
            } catch (InterruptedException e) {
                System.out.println("Daemon thread interrupted");
            }
        });

//        t1.setDaemon(true);--> Main thread started -->Main thread terminates
        t1.setDaemon(false);// so here all threads execute even after end of main thread
        t1.start();
        System.out.println("Main thread terminates");
    }
}
