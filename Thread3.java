class sumdemo extends Thread {
    int sum = 0;

    public void run() {
        synchronized (this) {
            for (int i = 0; i <= 10; i++) {
                sum = sum + i;
            }
            this.notify();
            System.out.println(sum);
        }
    }
}

public class Thread3 {
    public static void main(String[] args) throws Exception {
        sumdemo s = new sumdemo();
        s.start();
        synchronized (s) {
            s.wait();
            System.out.println(s.sum);
        }
    }
}