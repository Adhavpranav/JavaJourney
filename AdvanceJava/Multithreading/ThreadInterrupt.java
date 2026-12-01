package AdvanceJava.multithreading;

public class ThreadInterrupt {
    public static void main(String[] args) throws  InterruptedException {
        System.out.println("Main thread started");
        Thread t1=new Thread(()->{
            try{
                System.out.println("Thread start");
                Thread.sleep(5000);
                System.out.println("Thread finished");
            }catch (Exception e){
                System.out.println("Thread interrupt error");
            }
        });

        Thread t2=new Thread(()->{
            System.out.println("Thread start");
            while(!Thread.currentThread().isInterrupted()){
                System.out.println("Running");
            }
        });

        t2.start();
        Thread.sleep(2000);
        t2.interrupt();

//        t1.interrupt(); exception occur cause we call interrupt when thread was sleep
        System.out.println("Main thread finished");
    }
}
