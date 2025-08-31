package sem4;

class demot implements Runnable {
    @Override
    public void run() {
        System.out.println("this is thread 1");
    }
}

public class denoth {
    public static void main(String[] args) {
        demot d = new demot();
        Thread d1 = new Thread(d);
        d1.start();
        String s = d1.getName();
        System.out.println(s);
        d1.run();
        System.out.println(d1.getId());
        System.out.println(d1.getPriority());

    }
}
