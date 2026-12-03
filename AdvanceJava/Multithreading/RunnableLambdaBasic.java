package AdvanceJava.multithreading;

public class RunnableLambdaBasic {
    public static void main(String[] args) {
        Runnable task=()->{
            System.out.println(Thread.currentThread().getName());
              for(int i=1;i<=10;i++){
                  System.out.println(i);
              }
        };
        Thread thread=new Thread(task);
        thread.start();
    }
}
