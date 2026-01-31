public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("Safin", 23, 3.1);
        Student student2 = new Student("Siam", 25, 2.9);

        System.out.println(student1.name + " " + student1.age + " " + student1.gpa);
        student1.study();
        System.out.println(student2.name + " " + student2.age + " " + student2.gpa);
        student2.study();



    }
}
