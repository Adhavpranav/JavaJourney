package AdvanceJava.multithreading;

class Person{
    void displayPerson(){
        System.out.println("I am a person");
    }
}

class Student extends  Person implements  Runnable{
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("Student task is running");
        }
    }
}

public class RunnableWithInheritance {
    public static void main(String[] args) {
        Student s=new Student();
        s.displayPerson();
        Thread thread=new Thread(s,"StudentThread");
        thread.start();
    }
}
