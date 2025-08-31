package sem4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// import java.util.Arrays;

// public class parallle {
// public static void main(String[] args) {
// int num[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
// Arrays.stream(num).parallel().forEach(System.out::println);
// }
// }

public class parallle {
    public static void main(String[] args) {
        ExecutorService exe = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 10; i++) {
            exe.execute(new task(i));
        }
        exe.shutdown();

    }
}

class task implements Runnable {
    int id;

    task(int id) {
        this.id = id;
    }

    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}