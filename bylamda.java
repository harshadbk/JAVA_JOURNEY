public class bylamda {
    public static void main(String[] args) {
        Thread myt = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread is:" + i);
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        });
        myt.start();
    }
}
