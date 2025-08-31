
class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Hello world");
    }
}

public class treads {
    public static void main(String[] args) {
        System.out.println("Hello Aakruti");
        Runnable thread1 = () -> {
            System.out.println("We are using a Thread class like Runnable");
            System.out.println("We are implementing the Runnable interface");
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println("I love you Aakruti");
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread t = new Thread(thread1);
        t.setName("Harshad"); // Corrected the method name to setName
        t.start();

        Runnable r = () -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    System.out.println("24 X " + i + " = " + (24 * i));
                    Thread.sleep(2000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread t2 = new Thread(r);
        t2.start();

        Runnable r2 = new MyRunnable();
        Thread t4 = new Thread(r2);
        t4.start();

    }
}