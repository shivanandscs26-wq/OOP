import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

class Student {
    final String usn, name, branch;
    final double cgpa;
    Student(String usn, String name, String branch, double cgpa) {
        if (cgpa < 0 || cgpa > 10)
            throw new IllegalArgumentException("CGPA must be 0 to 10.");
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }
    public String toString() {
        return String.format("%s | %s | %s | CGPA %.2f", usn, name, branch, cgpa);
    }
}

class PlacementRegister {
    private final ArrayList<Student> students = new ArrayList<>();
    private final HashMap<String, Student> byUsn = new HashMap<>();
    void register(Student student) {
        if (byUsn.containsKey(student.usn)) {
            System.out.println("Already registered: " + student.usn);
            return;
        }
        students.add(student);
        byUsn.put(student.usn, student);
        System.out.println("Registered: " + student.usn);
    }
    void search(String usn) {
        Student student = byUsn.get(usn);
        System.out.println(student == null ? "Not found: " + usn : "Found: " + student);
    }
    void remove(String usn) {
        Student student = byUsn.remove(usn);
        if (student != null) students.remove(student);
        System.out.println(student == null ? "Not found: " + usn : "Removed: " + usn);
    }
    void display() {
        System.out.println("--- Registered Students (Iterator) ---");
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) System.out.println(iterator.next());
        System.out.println("Total registered: " + students.size());
    }
}

public class PlacementDemo {
    public static void main(String[] args) {
        PlacementRegister register = new PlacementRegister();
        Student first = new Student("1BM26CS001", "Ananya", "CSE", 8.75);
        register.register(first);
        register.register(new Student("1BM26CS002", "Rohan", "CSE", 8.10));
        register.register(first);
        register.display();
        register.search("1BM26CS001");
        register.search("UNKNOWN");
        register.remove("1BM26CS002");
        register.remove("UNKNOWN");
        register.search("1BM26CS002");
        register.display();
    }
}
