class Student {
    String name;
}

public class Main {
    public static void main(String[] args) {

        Student a = new Student();

        a.name = "Маша";

        Student b = a;

        b.name = "Аня";

        System.out.println(a.name);
        System.out.println(b.name);
    }
}