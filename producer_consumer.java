class Utility {
    private int i;
    private boolean flag;
    private int counter;

    public synchronized void set(int i) throws InterruptedException {
        while (flag) {
            wait();
        }

        this.i = i;
        flag = true;
        System.out.println("Producer: " + i);
        counter++;

        if (counter >= 10) {
            notifyAll();
            return;
        }

        notify();
    }

    public synchronized void get() throws InterruptedException {
        while (!flag && counter <= 10) {
            wait();
        }

        if (counter >= 10) {
            notifyAll();
            return;
        }

        flag = false;
        System.out.println("Consumer: " + i);
        notify();
    }
}

class Producer implements Runnable {
    private final Utility u;

    public Producer(Utility u) {
        this.u = u;
        new Thread(this, "Producer").start();
    }

    public void run() {
        int i = 0;
        while (true) {
            try {
                u.set(i++);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class Consumer implements Runnable {
    private final Utility u;

    public Consumer(Utility u) {
        this.u = u;
        new Thread(this, "Consumer").start();
    }

    public void run() {
        while (true) {
            try {
                u.get();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class producer_consumer {
    public static void main(String[] args) {
        Utility u = new Utility();
        new Producer(u);
        new Consumer(u);
    }
}
