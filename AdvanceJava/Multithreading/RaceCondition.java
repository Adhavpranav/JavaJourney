package AdvanceJava.multithreading;

import static AdvanceJava.multithreading.CounterClass.counter;

class CounterClass {
    public static int counter=0;
}

public class RaceCondition {
    public static void main(String[] args) throws  InterruptedException {

        Thread thread1 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter++;
            }
        });

        Thread thread2 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter++;
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(counter);
    }
}
