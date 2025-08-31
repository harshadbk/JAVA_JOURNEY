package sem4;

interface product {
    public void display();
}

class concreteproduct implements product {
    public void display() {
        System.out.println("hellow world");
    }
}

interface productfactory {
    public product createproduct();
}

class createfactoryproduct implements productfactory {
    public product createproduct() {
        return new concreteproduct();
    }
}

public class FactoryDesign {
    public static void main(String[] args) {
        productfactory pr = new createfactoryproduct();
        product prod = pr.createproduct();
        prod.display();
    }
}