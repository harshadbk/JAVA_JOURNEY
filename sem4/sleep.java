package sem4;

class demos implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("thread :" + (i + 1) + " is running");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

public class sleep {
    public static void main(String[] args) {
        demos d1 = new demos();
        Thread t1 = new Thread(d1);
        t1.run();
        System.out.println(t1.getId());
    }
}
