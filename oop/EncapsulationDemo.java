
class Sample {
    private void add(int a, int b) {
        System.out.println(a + b);
    }
    public void hello(int a, int b) {
        add(a, b);
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        Sample st = new Sample();
        st.hello(2, 3);
    }
}
