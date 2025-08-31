// import java.lang.Runnable;

// class mythread implements Runnable {
//     public void run() {
//         for (int i = 0; i <= 10; i++) {
//             System.out.println("the value of i is " + i);
//             try {
//                 Thread.sleep(1000);
//             } catch (Exception e) {
//                 System.out.println(e);
//             }
//         }
//     }
// }

// public class ThreadExample {
//     public static void main(String[] args) {
//         mythread m = new mythread();
//         Thread t = new Thread(m);
//         t.start();
//     }
// }

import java.lang.Runnable;

// class mythread implements Runnable {
//     public void run() {
//         for (int i = 0; i <= 10; i++) {
//             System.out.println("the value of another thread is " + i);
//             try {
//                 Thread.sleep(1000);
//             } catch (Exception e) {
//                 System.out.println(e);
//             }
//         }
//     }
// }

class mythread2 extends Thread {
    String name;

    mythread2(String name) {
        this.name = name;
    }

    public void run() {

        System.out.println("starting of our thread :" + name);

        for (int i = 10; i >= 1; i--) {
            System.out.println("the value of i is " + i);
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }

        System.out.println("ending of our thread :" + name);
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        // mythread m = new mythread();
        // Thread t = new Thread(m);
        mythread2 m2 = new mythread2("harsad");
        mythread2 m3 = new mythread2("aakruti");
        // t.start();
        m2.start();
        m3.start();

    }
}