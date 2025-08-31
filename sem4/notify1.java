
// class sumdemo extends Thread {
// int sum = 0;

// public void run() {
// for (int i = 0; i <= 10; i++) {
// sum += i;
// }
// System.out.println(sum);
// }
// }

// public class notify1 {
// public static void main(String[] args) throws Exception {
// sumdemo s = new sumdemo();
// sumdemo s2 = new sumdemo();
// sumdemo s3 = new sumdemo();
// s.start();
// System.out.println(s.sum);

// s2.start();
// System.out.println(s2.sum);

// s3.start();
// System.out.println(s3.sum);
// }
// }

// it may give wrong result in such case we use synchronized keyword for it

package sem4;

class sumdemo extends Thread {
    int sum = 0;

    public void run() {
        synchronized (this) {
            for (int i = 0; i <= 10; i++) {
                sum += i;
            }
            this.notify();
        }
        System.out.println(sum);
    }
}

public class notify1 {
    public static void main(String[] args) throws Exception {
        sumdemo s = new sumdemo();
        sumdemo s2 = new sumdemo();
        sumdemo s3 = new sumdemo();
        s.start();
        s2.start();
        s3.start();

        synchronized (s) {
            while (s.sum == 0) {
                s.wait();
            }
        }
        System.out.println(s.sum);

        synchronized (s2) {
            while (s2.sum == 0) {
                s2.wait();
            }
        }
        System.out.println(s2.sum);

        synchronized (s3) {
            while (s3.sum == 0) {
                s3.wait();
            }
        }
        System.out.println(s3.sum);
    }
}
