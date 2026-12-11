import java.util.Scanner;

enum Result { PASS, FAIL, ABSENT }

class Student {
    private final String usn, name;
    private final Integer marks;
    private final Result status;

    Student(String usn, String name, int score) {
        if (score < -1 || score > 100)
            throw new IllegalArgumentException("Marks must be -1 or 0 to 100.");
        this.usn = usn;
        this.name = name;
        marks = score; // Autoboxing: int to Integer.
        int value = marks; // Unboxing: Integer to int.
        status = value == -1 ? Result.ABSENT
                : value >= 40 ? Result.PASS : Result.FAIL;
    }
    void display() {
        System.out.println(usn + " | " + name + " | Marks: " + marks
                + " | Result: " + status);
    }
}

public class ResultDemo {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter number of students:");
            int count = Integer.parseInt(input.nextLine().trim());
            if (count < 1) throw new IllegalArgumentException("Invalid count.");
            Student[] students = new Student[count];
            for (int i = 0; i < count; i++) {
                System.out.println("Enter USN, name, marks on separate lines:");
                String usn = input.nextLine().trim();
                String name = input.nextLine().trim();
                int marks = Integer.parseInt(input.nextLine().trim());
                students[i] = new Student(usn, name, marks);
            }
            System.out.println("--- Examination Results ---");
            for (Student student : students) student.display();
        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }
}
