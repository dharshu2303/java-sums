
abstract class Parent {

    abstract void sound();

    void eat() {
        System.out.println("Eating");
    }

}

class Child extends Parent {

    @Override
    void sound() {
        System.out.println("barks");
    }
}

public class Abstraction {

    public static void main(String[] args) {
        Child c = new Child();
        c.eat();
        c.sound();

    }

}
