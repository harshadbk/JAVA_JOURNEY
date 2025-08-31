class outer {
    public void getgreet() {
        System.out.println("Hello Aakruti, how are you?");
    }

    public static int a = 89;

    class inner {
        public void getgreet() {
            System.out.println("Hello Aakruti, I love you.");
        }

        public void printstatic() {
            System.out.println("the value of static variable is " + a);
        }
    }
}

public class inner_nonstatic_class {
    public static void main(String[] args) {
        outer o = new outer();
        outer.inner i = o.new inner();
        i.getgreet();
        o.getgreet();
        i.printstatic();
    }
}
