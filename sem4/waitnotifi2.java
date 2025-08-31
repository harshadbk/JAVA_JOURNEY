package sem4;

class SumDemo extends Thread {
    int sum = 0;

    public void run() {
        synchronized (this) {
            for (int i = 0; i < 5; i++) {
                sum += i;
            }
            this.notify();
        }
    }
}

public class waitnotifi2 {
    public static void main(String[] args) throws Exception {
        SumDemo s = new SumDemo();
        synchronized (s) {
            s.start();
            s.wait();
            System.out.println(s.sum);
        }
    }
}
