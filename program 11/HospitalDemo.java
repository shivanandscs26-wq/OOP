import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientId;
    private T2 doctorAssigned;
    void addRecord(T1 patientId, T2 doctorAssigned) {
        this.patientId = patientId;
        this.doctorAssigned = doctorAssigned;
    }
    void displayRecord() {
        System.out.println("Patient ID: " + patientId
                + " | Doctor: " + doctorAssigned);
    }
}

public class HospitalDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        PatientRecord<String, String> first = new PatientRecord<>();
        PatientRecord<String, String> second = new PatientRecord<>();
        System.out.println("Enter alphanumeric patient ID:");
        String firstId = input.readLine().trim();
        System.out.println("Enter assigned doctor:");
        String firstDoctor = input.readLine().trim();
        first.addRecord(firstId, firstDoctor);
        System.out.println("Enter numeric patient ID (stored as String):");
        String secondId = input.readLine().trim();
        if (!secondId.matches("[0-9]+")) {
            System.out.println("Numeric patient ID must contain digits only.");
            return;
        }
        System.out.println("Enter assigned doctor:");
        second.addRecord(secondId, input.readLine().trim());
        System.out.println("--- Hospital Patient Records ---");
        first.displayRecord();
        second.displayRecord();
    }
}
