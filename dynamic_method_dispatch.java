
class animal {
    public void sound() {
        System.out.println("animal makes a sound");
    }
}

class cat extends animal {
    @Override
    public void sound() {
        System.out.println("cat makes myau sound ");
    }
}

class dog extends animal {
    @Override
    public void sound() {
        System.out.println("dog makes bark sound ");
    }
}

public class dynamic_method_dispatch {
    public static void main(String[] args) {

        animal a1 = new cat();
        a1.sound();
        animal a2 = new dog();
        a2.sound();
    }
}