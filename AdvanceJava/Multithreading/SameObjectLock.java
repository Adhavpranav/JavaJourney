package AdvanceJava.multithreading;


class PrinterClass {
    public synchronized void printNumbers(String threadName) {
        for(int i=1;i<=5;i++){
            System.out.println(threadName+":"+i);
            try{
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

public class SameObjectLock {
    public static void main(String[] args) {
        PrinterClass printer1=new PrinterClass();

        Thread thread1=new Thread(()->{
            printer1.printNumbers("thread1");
        });

        Thread thread2=new Thread(()->{
            printer1.printNumbers("thread2");
        });

        /*
            Here instance lock is same so only one thread can execute at a time
            method is synchronous and both thread have same lock so any thread 1/2 can execute its
            task then other join it 
         */

        thread1.start();
        thread2.start();
    }
}
