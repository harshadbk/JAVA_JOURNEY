
abstract class shape {
    abstract public void area();

    public void display() {
        System.out.println("this is shape");
    }
}

class square extends shape {
    int len;

    square(int len) {
        this.len = len;
    }

    public void area() {
        System.out.println("the area of square is " + (len * len));
    }
}

class rectangle extends shape {
    int len;
    int breadth;

    rectangle(int len, int breadth) {
        this.len = len;
        this.breadth = breadth;
    }

    public void area() {
        System.out.println("the area of rectangle is " + (len * breadth));
    }

}

public class abstract_class {
    public static void main(String[] args) {
        rectangle r = new rectangle(12, 16);
        r.display();
        r.area();

        square s = new square(34);
        s.display();
        s.area();
    }
}
