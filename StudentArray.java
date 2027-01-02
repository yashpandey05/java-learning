public class StudentArray {

    static class Student {
        String name;
        int rollNo;

        Student(String name, int rollNo) {
            this.name = name;
            this.rollNo = rollNo;
        }
    }

    public static void main(String[] args) {
        Student[] students = new Student[3];

        students[0] = new Student("Rahul", 101);
        students[1] = new Student("Priya", 102);
        students[2] = new Student("Amit", 103);

        for (Student s : students) {
            System.out.println(s.rollNo + " - " + s.name);
        }
    }
}