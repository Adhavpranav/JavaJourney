package AdvanceJava.multithreading;

public class ThreadPriority {
    public static void main(String[] args) {
//        System.out.println(Thread.currentThread().getPriority());//5
//        Thread.currentThread().setPriority(Thread.MAX_PRIORITY);
//        System.out.println(Thread.currentThread().getPriority());

        Thread t1 = new Thread(()->{
           for(int i=0;i<5;i++){
               System.out.println(Thread.currentThread().getName()+" -"+i);
           }
        });

        Thread t2 = new Thread(()->{
            for(int i=0;i<5;i++){
                System.out.println(Thread.currentThread().getName()+" -"+i);
            }
        });

        t1.setName("Worker-1");
        t1.setPriority(Thread.MAX_PRIORITY);

        t2.setName("Worker-2");
        t2.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();

        System.out.println("Main thread terminates");
    }
}
