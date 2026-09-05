class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Marks: " + this.marks);
    }

    void result() {
        if (this.marks > 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }

    void updateMarks(int n_m) {
        this.marks = n_m;
    }

    void report() {
        this.display();
        this.result();
    }
}

public class StudentReportCard {
    public static void main(String[] args) {
        Student s1 = new Student("Dharshini", 95);
        Student s2 = new Student("Neelu", 42);
        s1.updateMarks(100);
        s1.report();
        s2.report();
    }
}
