package study;

public class ThreadPractice {
    public static void main(String[] args){
        //the thread in java can used in two ways: thread class by extending and the runnable interface to be implemented
        myThread o1 = new myThread();
        o1.start();// this start function runs the "run" function
    }
};
class myThread extends Thread{
    @Override 
    public void run(){
        System.out.println("the thread class is extended and the run function override completed");
    }
};