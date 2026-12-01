package AdvanceJava.multithreading;

class MyThreadSleep extends  Thread{
    @Override
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+" -"+i);
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Interrupted");
            }
        }
    }
}

public class ThreadSleep {
    public static void main(String[] args) {
        MyThreadSleep first = new MyThreadSleep();
        MyThreadSleep second = new MyThreadSleep();


        first.setName("first");
        second.setName("second");

        first.start();
        second.start();
    }
}
