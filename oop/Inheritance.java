class Parent {

    void eat() {
        System.out.println("Eating");
    }
}

class Child extends Parent {

    void sound() {
        System.out.println("Barks");
    }
}

class Grandchild extends Child {

}

public class Inheritance {
    public static void main(String[] args) {

        Child c = new Child();

        c.eat();      // inherited from Parent
        c.sound();    // Child's own method

        Grandchild gc = new Grandchild();

        gc.eat();     // inherited from Parent
        gc.sound();   // inherited from Child
    }
}