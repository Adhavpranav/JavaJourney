package AdvanceJava.multithreading;

class Mythread extends Thread{
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName()+" Count-:"+i);
        }
        try{
            Thread.sleep(500);
        }catch (InterruptedException e){
            System.out.println("Interrupted");
        }
    }
}

public class ThreadClass {
    public static void main(String[] args) {
        Mythread t1 = new Mythread();
        Mythread t2 = new Mythread();

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        t1.start();
        t2.start();
    }
}
