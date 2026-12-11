import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    private static final long serialVersionUID = 1L;
    SeatAlreadyBookedException(String message) { super(message); }
}

class Reservation {
    private final boolean[] seats = new boolean[5];
    void reserveSeat(int seat) throws SeatAlreadyBookedException {
        if (seat < 1 || seat > seats.length)
            throw new IllegalArgumentException("Seat must be between 1 and 5.");
        if (seats[seat - 1])
            throw new SeatAlreadyBookedException("Seat " + seat + " is booked.");
        seats[seat - 1] = true;
        System.out.println("Seat " + seat + " reserved successfully.");
    }
}

public class ReservationDemo {
    public static void main(String[] args) {
        Reservation reservation = new Reservation();
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter number of reservation attempts:");
            int attempts = Integer.parseInt(input.nextLine().trim());
            if (attempts < 1)
                throw new IllegalArgumentException("Attempts must be positive.");
            for (int i = 1; i <= attempts; i++) {
                boolean success = false;
                try {
                    System.out.println("Attempt " + i + ": enter seat number:");
                    int seat = Integer.parseInt(input.nextLine().trim());
                    reservation.reserveSeat(seat);
                    success = true;
                } catch (NumberFormatException error) {
                    System.out.println("Invalid input: enter an integer.");
                } catch (SeatAlreadyBookedException error) {
                    System.out.println("Booking error: " + error.getMessage());
                } catch (IllegalArgumentException error) {
                    System.out.println("Invalid seat: " + error.getMessage());
                } finally {
                    System.out.println("Transaction completed: "
                            + (success ? "SUCCESS" : "FAILED"));
                }
            }
        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }
}
