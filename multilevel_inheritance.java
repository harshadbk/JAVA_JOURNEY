
class grandfather {
    void displaygrandfather() {
        System.out.println("this is grandfather method ");
    }
}

class parent extends grandfather {
    void displaygrandfather() {
        super.displaygrandfather();
        System.out.println("this is parent method");
    }
}

class child extends parent {
    void displaygrandfather() {
        super.displaygrandfather();
        System.out.println("this is child method ");
    }
}

public class multilevel_inheritance {
    public static void main(String[] args) {
        child c = new child();
        c.displaygrandfather();
    }
}
