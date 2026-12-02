package study;
// a thread is the smallest part of a process
public class ThreadPractice {
    public static void main(String[] args){
        //the thread in java can used in two ways: thread class by extending and the runnable interface to be implemented
        myThread o1 = new myThread();
        o1.start();// this start function runs the "run" function and creates a new thread
        //after the thread is created, the JVM will give this thread a Stack space and Program Counter(PC) from CPU
    }
};
class myThread extends Thread{
    @Override 
    public void run(){
        System.out.println("the thread class is extended and the run function override completed");
    }
};