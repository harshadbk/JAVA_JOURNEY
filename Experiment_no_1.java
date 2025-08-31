// EXPERIMENT NO 1.1

// class MyRunnable implements Runnable {
// public void run() {
// for (int i = 1; i < 6; i++) {
// System.out.println("Runnable Interface: " + i);
// }
// }
// }

// public class Experiment_no_1 {
// public static void main(String[] args) {
// MyRunnable myRunnable = new MyRunnable();
// Thread thread = new Thread(myRunnable);
// thread.start();
// }
// }

// EXPERIMENT NO 1.2

// class MyThread extends Thread {
// public void run() {
// for (int i = 1; i < 6; i++) {
// System.out.println("Thread Class: " + i);
// }
// }
// }

// public class Experiment_no_1 {
// public static void main(String[] args) {
// MyThread myThread = new MyThread();
// myThread.start();
// }
// }

// experiement no 1.3

// class MyThread extends Thread {
// public void run() {
// for (int i = 1; i < 6; i++) {
// try {
// Thread.sleep(1000);
// System.out.println("Thread Class: " + i);
// }

// catch (Exception e) {
// System.out.println(e);
// }
// }
// }
// }

// public class Experiment_no_1 {
// public static void main(String[] args) {
// MyThread myThread = new MyThread();
// myThread.start();
// }
// }

// experiment no 1.4

public class Experiment_no_1 {
    public static void main(String[] args) {
        Thread myThread = new Thread(() -> {
            for (int i = 1; i < 6; i++) {
                System.out.println("lambda thread : " + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        myThread.start();
    }
}