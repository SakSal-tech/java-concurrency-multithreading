package com.threads;

public class MultiThreading{
    public static void main (String[] args){
        // create five objects of MultiThreadExample
        for( int i=0; i <5; i++){
            MultiThreadExample multiThread  = new MultiThreadExample(i);
            multiThread.start();
        }
    }
}