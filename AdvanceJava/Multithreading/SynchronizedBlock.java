package AdvanceJava.multithreading;

class Counter{
    int count=0;
    public void increment(){
        System.out.println("Started "+Thread.currentThread().getName());
        synchronized (this){
//            System.out.println(Thread.currentThread().getName()+":"+count);
            //it's a block level syn...
            count++;
        }
        System.out.println("Ended "+Thread.currentThread().getName());
    }
}

public class SynchronizedBlock {
    public static void main(String[] args) throws  InterruptedException {

        Counter counter=new Counter();

        Thread thread1=new Thread(()->{
           for(int i=0;i<1000;i++){
               counter.increment();
           }
        });

        Thread thread2=new Thread(()->{
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(counter.count);
    }
}
