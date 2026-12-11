# Bus Reservation Thread Synchronization

Show two customers booking the same seat, the race without synchronization, and safe access with synchronization. A barrier deliberately exposes the unsafe race. Thread message order/winning customer may vary.

## Source code

- [BusReservationDemo.java](BusReservationDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Bus Reservation Thread Synchronization: code and output in the supplied jGRASP template](BusReservationDemo-jgrasp-01.png)

![Bus Reservation Thread Synchronization: code and output in the supplied jGRASP template](BusReservationDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out BusReservationDemo.java
java -cp out BusReservationDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Verified output

```text
--- Without synchronization (forced race) ---
Customer A booked seat 1.
Customer B booked seat 1.
Successful bookings for one seat: 2
--- With synchronization ---
Customer A booked seat 1.
Customer B: seat 1 already booked.
Successful bookings for one seat: 1
```
