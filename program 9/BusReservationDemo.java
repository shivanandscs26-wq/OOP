import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;

class BusReservation {
    private boolean booked;
    private final AtomicInteger bookings = new AtomicInteger();
    private final CyclicBarrier checkBarrier = new CyclicBarrier(2);

    void reserveUnsafe(String customer) {
        boolean available = !booked;
        try {
            // Make both threads check before either updates the seat.
            checkBarrier.await();
        } catch (Exception error) {
            throw new RuntimeException(error);
        }
        if (available) {
            booked = true;
            bookings.incrementAndGet();
            System.out.println(customer + " booked seat 1.");
        }
    }

    synchronized void reserveSafe(String customer) {
        if (!booked) {
            booked = true;
            bookings.incrementAndGet();
            System.out.println(customer + " booked seat 1.");
        } else {
            System.out.println(customer + ": seat 1 already booked.");
        }
    }
    int getBookings() { return bookings.get(); }
}

public class BusReservationDemo {
    static void demonstrate(boolean safe) throws InterruptedException {
        BusReservation bus = new BusReservation();
        Thread first = new Thread(() -> {
            if (safe) bus.reserveSafe("Customer A");
            else bus.reserveUnsafe("Customer A");
        });
        Thread second = new Thread(() -> {
            if (safe) bus.reserveSafe("Customer B");
            else bus.reserveUnsafe("Customer B");
        });
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Successful bookings for one seat: " + bus.getBookings());
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Without synchronization (forced race) ---");
        demonstrate(false);
        System.out.println("--- With synchronization ---");
        demonstrate(true);
    }
}
