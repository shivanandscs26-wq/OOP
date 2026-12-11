# Railway Reservation Exception Handling

Handle invalid seats and incorrect input, throw SeatAlreadyBookedException, use multiple catch clauses, and report transaction status in finally.

## Source code

- [ReservationDemo.java](ReservationDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Railway Reservation Exception Handling: code and output in the supplied jGRASP template](ReservationDemo-jgrasp-01.png)

![Railway Reservation Exception Handling: code and output in the supplied jGRASP template](ReservationDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out ReservationDemo.java
java -cp out ReservationDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Sample input

```text
4
2
2
9
abc
```

### Verified output

```text
Enter number of reservation attempts:
Attempt 1: enter seat number:
Seat 2 reserved successfully.
Transaction completed: SUCCESS
Attempt 2: enter seat number:
Booking error: Seat 2 is booked.
Transaction completed: FAILED
Attempt 3: enter seat number:
Invalid seat: Seat must be between 1 and 5.
Transaction completed: FAILED
Attempt 4: enter seat number:
Invalid input: enter an integer.
Transaction completed: FAILED
```
