
class Parent {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

}

public class MethodOverload {

    public static void main(String[] args) {
        Parent p = new Parent();
        System.out.println(p.add(1, 2));
        System.out.println(p.add(1.8765456, 8.243212));
        System.out.println(p.add(2, 5, 23));

    }

}
