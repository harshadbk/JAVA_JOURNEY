class MyClass {

    static int staticVariable = 10;

    MyClass(int value) {
        staticVariable = value;
    }

    static void displayStaticVariable() {
        System.out.println("Static Variable: " + staticVariable);
    }
}

public class static_variable {
    public static void main(String[] args) {
        MyClass obj1 = new MyClass(20);
        MyClass obj2 = new MyClass(30);

        System.out.println("Static Variable from obj1: " + obj1.staticVariable);
        System.out.println("Static Variable from obj2: " + obj2.staticVariable);

        MyClass.displayStaticVariable();
    }
}
