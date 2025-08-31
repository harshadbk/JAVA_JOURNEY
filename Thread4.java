import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class tdemo extends Thread {
    String name;

    tdemo(String name) {
        this.name = name;
    }

    public void run() {
        System.out.println("starting of our thread :" + name);
        System.out.println("name of the thread :" + name);
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("ending of our thread :" + name);
    }

}

public class Thread4 {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for (int i = 1; i <= 10; i++) {
            Thread t1 = new tdemo("harshad" + i);
            executorService.execute(t1);
        }

        executorService.shutdown();

        while (!executorService.isTerminated()) {

        }
        System.out.println("succesfully done all threads ");

    }
}
