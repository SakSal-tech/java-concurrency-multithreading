package com.threads;

public class MultiThreadExample  extends Thread{
    private int threadNumber;

    // added a constructor to pass a threadNumber to see which thread is printed
    public MultiThreadExample(int threadNumber){
        this.threadNumber = threadNumber;
    }
    @Override
    public void run(){
    // count numbers 1 to 5
    for (int i =1; i <=5; i++){
        System.out.println(i + "\tThread Number: " + threadNumber);

        try{
        // sleep for 1 second between printing out each number for me to watch easier
        Thread.sleep(1000);         
        } catch(InterruptedException e){
            System.out.println(e);
        }
        }
    }    
}
