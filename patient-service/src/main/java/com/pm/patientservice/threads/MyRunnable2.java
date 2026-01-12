package com.pm.patientservice.threads;

public class MyRunnable2 implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try{
                Thread.sleep(1000);
                System.out.println("WASSIM "+i);

                System.out.println(Thread.currentThread().getName());

            }catch (InterruptedException e){
                System.out.println(Thread.currentThread().getName());
            }
        }
    }
}
