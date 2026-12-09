package lap4;

public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;
        student1.displayInfo();

        Student student2 = new Student();
        student2.name = "dog";
        student2.score = 65;
        student2.displayInfo();

        Student student3 = new Student();
        student3.name = "cat";
        student3.score = 73;
        student3.displayInfo();

        Student student4 = new Student();
        student4.name = "fpongpetak";
        student4.score = 55;
        student4.displayInfo();
    }
}