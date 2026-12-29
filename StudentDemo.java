class Student {
    String name;
    int rollNo;
    static int count = 0;

    Student(String n, int r) {
        this.name = n;
        this.rollNo = r;
        count++;
    }

    void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Roll No: " + this.rollNo);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student("Yash", 10);
        Student student2 = new Student("Rahul", 20);
        Student student3 = new Student("Priya", 30);

        student1.display();
        student2.display();
        student3.display();

        System.out.println("Total students: " + Student.count);
    }
}