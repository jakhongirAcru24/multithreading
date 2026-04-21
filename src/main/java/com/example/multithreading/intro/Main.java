package com.example.multithreading.intro;

import lombok.RequiredArgsConstructor;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello World!");

        SharedClass sharedClass = new SharedClass();
        Thread thread1 = new Thread1(sharedClass);
        Thread thread2 = new Thread2(sharedClass);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println("main " + sharedClass.item);
    }



    @RequiredArgsConstructor
    public static class Thread1 extends Thread {
        private final SharedClass sharedClass;

        public void run(){
            for (int i = 0; i < 10; i++) {
                sharedClass.increment();
                System.out.println("increment " + sharedClass.item);
            }
        }
    }

    public static class Thread2 extends Thread {
        private final SharedClass sharedClass;

        public Thread2(SharedClass sharedClass) {
            this.sharedClass = sharedClass;
        }

        public void run(){
            for (int i = 0; i < 10; i++) {
                sharedClass.decrement();
                System.out.println("decrement " + sharedClass.item);
            }
        }
    }

    public static class SharedClass {
        private int item;

        public void increment() {
            item++;
        }

        public void decrement() {
            item--;
        }
    }

}
