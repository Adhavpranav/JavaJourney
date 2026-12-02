package AdvanceJava.multithreading;

class EvenTask implements  Runnable {
    @Override
    public void run() {
        for(int i=1;i<=20;i++){
            if(i%2==0){
                System.out.println(Thread.currentThread().getName()+" "+i);
            }
        }
    }
}

class OddTask implements  Runnable{
    @Override
    public void run() {
        for(int i=1;i<=20;i++){
            if(i%2!=0){
                System.out.println(Thread.currentThread().getName()+" "+i);
            }
        }
    }
}

public class EvenOddRunnable{
    public static void main(String[] args) {
        EvenTask evenTask = new EvenTask();
        OddTask oddTask = new OddTask();

        Thread thread1=new Thread(evenTask,"EvenThread");
        Thread thread2=new Thread(oddTask,"OddThread");

        thread1.start();
        thread2.start();
    }
}
