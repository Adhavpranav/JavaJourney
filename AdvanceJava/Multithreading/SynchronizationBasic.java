package AdvanceJava.multithreading;

class Demo{
    int counter=0;

    public synchronized void increment(){
        counter++;
    }
}
public class SynchronizationBasic {
    public static void main(String[] args) throws  InterruptedException {

        Demo demo=new Demo();

        Thread thread1=new Thread(()->{
            System.out.println("Thread one enter");
               for(int i=0;i<1000;i++){
                   demo.increment();
               }
            System.out.println("Thread one exit");
        });

        Thread thread2=new Thread(()->{
            System.out.println("Thread two enter");
                for(int i=0;i<1000;i++){
                    demo.increment();
                }
            System.out.println("Thread two exit");
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
        System.out.println(demo.counter);
    }
}
