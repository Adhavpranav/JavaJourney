package AdvanceJava.multithreading;

class SharedData{
    static volatile boolean flag=false;
}

public class ThreadVisibility {
    public static void main(String[] args) throws  InterruptedException {

        Thread thread1 = new Thread(()->{
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            SharedData.flag = true;
            System.out.println("Flag updated to true");
        });

        Thread thread2 = new Thread(()->{
            while(!SharedData.flag){
                //waiting for flag to become true
            }
            System.out.println("Thread 2 detected the update!");
        });

        thread2.start();
        thread1.start();

        thread1.join();
        thread2.join();
    }
}
