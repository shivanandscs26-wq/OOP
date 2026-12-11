# Parking Charge Interface

Implement ParkingCharge using VehicleParking, TwoWheeler and FourWheeler. First two hours: Rs.20/hour and Rs.50/hour; additional hours: Rs.10/hour and Rs.30/hour respectively.

## Source code

- [ParkingDemo.java](ParkingDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Parking Charge Interface: code and output in the supplied jGRASP template](ParkingDemo-jgrasp-01.png)

![Parking Charge Interface: code and output in the supplied jGRASP template](ParkingDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out ParkingDemo.java
java -cp out ParkingDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Verified output

```text
--- Parking Charges ---
KA01AB1234 | Two-wheeler | 5 hours | Rs. 70.00
KA02CD5678 | Four-wheeler | 4 hours | Rs. 160.00
KA03EF1111 | Two-wheeler | 2 hours | Rs. 40.00
KA04GH2222 | Four-wheeler | 0 hours | Rs. 0.00
```
