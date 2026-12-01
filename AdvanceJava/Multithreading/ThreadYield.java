package AdvanceJava.multithreading;

public class ThreadYield {
    public static void main(String[] args) {
        Thread t1=new Thread(()->{
            for(int i=1;i<=5;i++){
                System.out.println(Thread.currentThread().getName() + " : " + i);
                Thread.yield();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=1;i<=5;i++){
                System.out.println(Thread.currentThread().getName() + " : " + i);
            }
        });

        t1.setName("First");
        t2.setName("Second");

        t1.start();
        t2.start();

    }
}
