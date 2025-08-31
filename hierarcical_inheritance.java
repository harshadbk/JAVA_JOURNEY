class box {
    int size;
    String shape;
    String color;

    public box(int size, String shape, String color) {
        this.size = size;
        this.shape = shape;
        this.color = color;
    }

    public void printvar() {
        System.out.println("size is :" + size + " cm");
        System.out.println("shape is :" + shape);
        System.out.println("color is :" + color);
    }

}

class rectangle extends box {
    int price;

    rectangle(int size, String shape, String color, int price) {
        super(size, shape, color);
        this.price = price;
    }

    @Override
    public void printvar() {
        super.printvar();
        System.out.println("the price of rectangle is :" + price + " thousand");
    }

}

class circle extends box {
    float circumference;

    circle(int size, String shape, String color, float circumference) {
        super(size, shape, color);
        this.circumference = circumference;
    }

    @Override
    public void printvar() {
        super.printvar();
        System.out.println("circumference :" + circumference);
    }
}

public class hierarcical_inheritance {
    public static void main(String[] args) {
        System.out.println("data for rectanle ");
        rectangle r = new rectangle(12, "square", "pink", 89);
        r.printvar();
        System.out.println("data for circle ");
        circle c = new circle(12, "square", "pink", 89.98f);
        c.printvar();
    }
}