package com.pm.patientservice.threads;

public class MyRunnable implements Runnable {


    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName());
                System.out.println("HELLO "+i);
            }catch (InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
