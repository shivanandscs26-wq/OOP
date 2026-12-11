import java.util.Locale;
import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter student email address:");
            String email = input.nextLine();
            String clean = email.trim();
            int at = clean.indexOf('@');
            if (at <= 0 || at != clean.lastIndexOf('@')
                    || at == clean.length() - 1 || clean.contains(" ")) {
                System.out.println("Invalid email address.");
                return;
            }
            System.out.println("Enter prefix to check:");
            String prefix = input.nextLine();
            System.out.println("Enter text to search for:");
            String text = input.nextLine();
            System.out.println("Enter second email for comparison:");
            String second = input.nextLine().trim();
            String username = clean.substring(0, at);
            String domain = clean.substring(at + 1);
            String lower = clean.toLowerCase(Locale.ROOT);
            System.out.println("1. Original length: " + email.length());
            System.out.println("2. Username: " + username);
            System.out.println("3. Domain: " + domain);
            System.out.println("   Institution domain: "
                    + domain.equalsIgnoreCase("bmsce.ac.in"));
            System.out.println("4. Lowercase: " + lower);
            System.out.println("5. Starts with prefix: " + clean.startsWith(prefix));
            System.out.println("6. Ends with institution domain: "
                    + lower.endsWith("@bmsce.ac.in"));
            String updated = domain.equalsIgnoreCase("bmsce.ac.in")
                    ? username + "@cse.bmsce.ac.in" : clean;
            System.out.println("7. Updated domain: " + updated);
            System.out.println("8. Contains text: " + clean.contains(text));
            System.out.println("9. Trimmed: [" + clean + "]");
            System.out.println("10. Equal ignoring case: "
                    + clean.equalsIgnoreCase(second));
        }
    }
}
