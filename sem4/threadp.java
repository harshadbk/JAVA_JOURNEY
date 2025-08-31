// package sem4;

// import java.util.concurrent.Executor;
// import java.util.concurrent.ExecutorService;
// import java.util.concurrent.Executors;

// class tpool extends Thread {
//     String name;

//     public tpool(String name) {
//         this.name = name;
//     }

//     public void run() {
//         System.out.println("Thread started  " + name);
//         try {
//             Thread.sleep(1000);
//         } catch (Exception e) {
//             System.out.println(e);
//         }
//         System.out.println("my work is finished" + name);
//     }
// }

// public class threadp {
//     public static void main(String[] args) throws Exception {
//         ExecutorService ex = Executors.newFixedThreadPool(5);
//         for (int i = 0; i < 10; i++) {
//             Thread t1 = new tpool("Thread :" + i);
//             ex.execute(t1);
//         }
//         // ex.shutdown();
//         while (!ex.isTerminated()) {
//         }
//         System.out.println("Successfully done all methods");
//     }
// }

package sem4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class tpool extends Thread {
    String name;

    public tpool(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println("Thread started " + name);
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Thread ends " + name);
    }
}

public class threadp {
    public static void main(String[] args) {
        ExecutorService ex = Executors.newFixedThreadPool(5);
        for (int i = 1; i <= 10; i++) {
            Thread t1 = new tpool("Thread" + i);
            ex.execute(t1);
        }
        ex.shutdown();
        while (!ex.isTerminated()) {

        }
        System.out.println("execute all Threads");
    }
}