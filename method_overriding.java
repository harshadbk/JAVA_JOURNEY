
class calculation {
    int a;
    int b;

    calculation(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void add() {
        System.out.println("the addition of 2 elements is " + (a + b));
    }
}

class addition extends calculation {
    int a;
    int b;

    addition(int a, int b, int c, int d) {
        super(c, d);
        this.a = a;
        this.b = b;
    }

    @Override
    public void add() {
        super.add();
        System.out.println("the addition of 2 elements is " + (a + b));
    }
}

public class method_overriding {
    public static void main(String[] args) {

        addition a = new addition(12, 54, 12, 54);
        a.add();
    }
}