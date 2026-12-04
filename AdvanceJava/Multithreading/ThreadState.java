package AdvanceJava.multithreading;

public class ThreadState {
    public static void main(String[] args) throws InterruptedException {

        Thread current = Thread.currentThread();

        Thread thread1 = new Thread(() -> {
            System.out.println("Inside Thread: "
                    + Thread.currentThread().getState());
        });

        System.out.println("Before start: " + thread1.getState());

        thread1.start();

        System.out.println("After start: " + thread1.getState());

        Thread.sleep(2000);

        System.out.println("After completion: " + thread1.getState());
    }
}
