package AdvanceJava.multithreading;

class SharedInfo{
    static int number = 0;
    static boolean ready = false;
}

public class InstructionReorderingProblem {
    public static void main(String[] args) {
        Thread thread1=new Thread(()->{
            SharedInfo.number=10;
            SharedInfo.ready=true;
        });

        Thread thread2=new Thread(()->{
            if(SharedInfo.ready){
                System.out.println(SharedInfo.number);
            }
        });

        thread1.start();
        thread2.start();
    }
}
