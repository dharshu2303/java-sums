interface Parent {
    void sound();
    void eat();
}

interface Grandparent {
    void skill1();
}

class Child implements Parent, Grandparent {

    @Override
    public void sound() {
        System.out.println("Barks");
    }

    @Override
    public void eat() {
        System.out.println("Eating");
    }

    @Override
    public void skill1() {
        System.out.println("Dancing");
    }
}

public class Interface {
    public static void main(String[] args) {

        Child c1 = new Child();

        c1.eat();
        c1.sound();
        c1.skill1();
    }
}