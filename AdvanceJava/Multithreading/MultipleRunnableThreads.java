package AdvanceJava.multithreading;

class WelcomeTask implements Runnable{
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("Welcome to Java -"+Thread.currentThread().getName());
        }
    }
}

public class MultipleRunnableThreads {
    public static void main(String[] args) {
        WelcomeTask task = new WelcomeTask();

        Thread thread1 = new Thread(task,"Worker-1");
        Thread thread2 = new Thread(task,"Worker-2");
        Thread thread3 = new Thread(task,"Worker-3");

        thread1.start();
        thread2.start();
        thread3.start();
    }
}
