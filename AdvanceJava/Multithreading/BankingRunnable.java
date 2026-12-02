package AdvanceJava.multithreading;

class DepositTask implements  Runnable{
    @Override
    public void run() {
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+" Depositing "+i+"000");
        }
    }
}

class WithdrawTask implements  Runnable{
    @Override
    public void run() {
        for(int i=5;i>=1;i--){
            System.out.println(Thread.currentThread().getName()+" Withdraw "+i+"000");
        }
    }
}

public class BankingRunnable {
    public static void main(String[] args) {
        DepositTask depositTask = new DepositTask();
        WithdrawTask withdrawTask = new WithdrawTask();

        Thread depositThread = new Thread(depositTask,"DepositThread");
        Thread withdrawThread = new Thread(withdrawTask,"WithdrawThread");

        depositThread.start();
        withdrawThread.start();
    }
}
