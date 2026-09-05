public class ConstructorDemo {
    String name = "";
    ConstructorDemo(String dep) {
        name = dep;
    }

    public static void main(String[] args) {
        ConstructorDemo ob = new ConstructorDemo("IT");
        System.out.println(ob.name);
        ConstructorDemo ac = new ConstructorDemo("ITd");
        System.out.println(ac.name);
        ConstructorDemo oc = new ConstructorDemo("ITsa");
        System.out.println(oc.name);
    }
}
