public class Student {
    int roll;
    String name;

    void run() {
        System.out.println("Running...");
    }

    public class StudentApp {
        public static void main(String[] args) {
            Student s1 = new Student();
            s1.roll = 12;
            s1.name = "Raja";
            System.out.println(s1.roll);
            System.out.println(s1.name);
            s1.run();
        }
    }
}