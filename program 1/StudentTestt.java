import java.util.Scanner;

class Student {
    private String usn;
    private String name;

    void acceptDetails(Scanner input) {
        System.out.println("Enter USN (1 to 10 characters):");
        usn = input.nextLine().trim();
        if (usn.isEmpty() || usn.length() > 10)
            throw new IllegalArgumentException("Invalid USN.");
        System.out.println("Enter name:");
        name = input.nextLine().trim();
        if (name.isEmpty())
            throw new IllegalArgumentException("Name cannot be empty.");
    }

    void displayDetails() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class StudentTestt {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter number of students:");
            int count = Integer.parseInt(input.nextLine().trim());
            if (count < 1 || count > 100)
                throw new IllegalArgumentException("Count must be 1 to 100.");
            Student[] students = new Student[count];
            for (int i = 0; i < count; i++) {
                System.out.println("Student " + (i + 1));
                students[i] = new Student();
                students[i].acceptDetails(input);
            }
            System.out.println("--- Student Details ---");
            for (Student student : students) student.displayDetails();
        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }
}
