// class Geek1 extends Thread {
//     public void run() {
//         synchronized (this) {
//             System.out.println(
//                     Thread.currentThread().getName()
//                             + "...starts");
//             try {
//                 this.wait();
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//             System.out.println(
//                     Thread.currentThread().getName()
//                             + "...notified");
//         }
//     }
// }

// class Geek2 extends Thread {
//     Geek1 geeks1;

//     Geek2(Geek1 geeks1) {
//         this.geeks1 = geeks1;
//     }

//     public void run() {
//         synchronized (this.geeks1) {
//             System.out.println(
//                     Thread.currentThread().getName()
//                             + "...starts");

//             try {
//                 this.geeks1.wait();
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//             System.out.println(
//                     Thread.currentThread().getName()
//                             + "...notified");
//         }
//     }
// }

// class Geek3 extends Thread {
//     Geek1 geeks1;

//     Geek3(Geek1 geeks1) {
//         this.geeks1 = geeks1;
//     }

//     public void run() {
//         synchronized (this.geeks1) {
//             System.out.println(
//                     Thread.currentThread().getName()
//                             + "...starts");
//             this.geeks1.notify();
//             System.out.println(
//                     Thread.currentThread().getName()
//                             + "...notified");
//         }
//     }
// }

// class wait {
//     public static void main(String[] args)
//             throws InterruptedException {

//         Geek1 geeks1 = new Geek1();
//         Geek2 geeks2 = new Geek2(geeks1);
//         Geek3 geeks3 = new Geek3(geeks1);
//         Thread t1 = new Thread(geeks1, "Thread-1");
//         Thread t2 = new Thread(geeks2, "Thread-2");
//         Thread t3 = new Thread(geeks3, "Thread-3");
//         t1.start();
//         t2.start();
//         Thread.sleep(100);
//         t3.start();
//     }
// }

// import java.util.Arrays;

// public class wait {
//     public static void main(String[] args) {
//         // Create a list of numbers
//         int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

//         // Using parallel stream to perform parallel processing
//         Arrays.stream(numbers)
//                 .parallel()
//                 .forEach(System.out::println);
//     }
// }

// import java.util.concurrent.ExecutorService;
// import java.util.concurrent.Executors;

// public class wait {
//     public static void main(String[] args) {

//         ExecutorService executorService = Executors.newFixedThreadPool(5);

//         for (int i = 0; i < 10; i++) {
//             executorService.execute(new Task(i));
//         }

//         executorService.shutdown();
//     }
// }

// class Task implements Runnable {
//     private int taskId;

//     public Task(int taskId) {
//         this.taskId = taskId;
//     }

//     @Override
//     public void run() {
//         System.out.println("Task " + taskId + " is being executed by thread " + Thread.currentThread().getName());
//     }
// }

// import java.util.concurrent.ExecutorService;
// import java.util.concurrent.Executors;

// public class wait {
//     public static void main(String[] args) {
//         ExecutorService executorService = Executors.newFixedThreadPool(3);

//         for (int i = 0; i < 5; i++) {
//             executorService.submit(new Task(i));
//         }
//         executorService.shutdown();
//     }
// }

// class Task implements Runnable {
//     private int taskId;

//     public Task(int taskId) {
//         this.taskId = taskId;
//     }

//     @Override
//     public void run() {
//         System.out.println("Task " + taskId + " is being executed by thread " + Thread.currentThread().getName());
//     }
// }

import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

public class wait {
    public static void main(String[] args) {

        ForkJoinPool forkJoinPool = new ForkJoinPool();

        int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        SumTask sumTask = new SumTask(numbers, 0, numbers.length);

        int result = forkJoinPool.invoke(sumTask);

        System.out.println("Sum of the array: " + result);

        forkJoinPool.shutdown();
    }
}

class SumTask extends RecursiveTask<Integer> {
    private int[] array;
    private int start;
    private int end;

    public SumTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start <= 2) {
            int sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            return sum;
        } else {
            int mid = (start + end) / 2;
            SumTask leftTask = new SumTask(array, start, mid);
            SumTask rightTask = new SumTask(array, mid, end);

            leftTask.fork();
            rightTask.fork();

            int leftResult = leftTask.join();
            int rightResult = rightTask.join();

            return leftResult + rightResult;
        }
    }
}
