// print even and odd in increasing order using two threads
public class evenOrOdd {
    static int count=0;
    static int max=100;
    static Object lock = new Object();
    static class odd extends Thread{
         public void run(){
            synchronized(lock){
                while (count<max) {
                    while (count%2==0) {
                        try{
                            lock.wait();
                        }catch(Exception e){}
                    }      
                    System.out.println("Odd Number: "+ count);
                    count++;
                    lock.notify();  }}}}
    static class even extends Thread{
         public void run(){
            synchronized(lock){
                while (count<max) {
                    while (count%2==1) {
                        try{
                            lock.wait();
                        }catch(Exception e){}
                    }      
                    System.out.println("Even Number: "+ count);
                    count++;
                    lock.notify();  }}}}
public static void main(String args[]){
        even e = new even();
        odd o = new odd();
        o.start(); 
        e.start();}}
