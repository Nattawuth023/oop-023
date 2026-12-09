
public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;

        Student student2 = new Student();
        student2.name = "dog";
        student2.score = 65;

        Student student3 = new Student();
        student3.name = "cat";
        student3.score = 73;

        Student student4 = new Student();
        student4.name = "fpongpetak";
        student4.score = 55;

        System.out.println(student1.name + " score " + student1.score + " grade " + student1.calculateGrade());
        System.out.println(student2.name + " score " + student2.score + " grade " + student2.calculateGrade());
        System.out.println(student3.name + " score " + student3.score + " grade " + student3.calculateGrade());
        System.out.println(student4.name + " score " + student4.score + " grade " + student4.calculateGrade());
    }
}