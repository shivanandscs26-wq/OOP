# Energy Sources and Dynamic Method Dispatch

Extend abstract EnergySource with SolarEnergy and WindEnergy. Efficiency = generated energy / 5000 or 8000, multiplied by 100. Use an EnergySource reference.

## Source code

- [Main.java](Main.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Energy Sources and Dynamic Method Dispatch: code and output in the supplied jGRASP template](Main-jgrasp-01.png)

![Energy Sources and Dynamic Method Dispatch: code and output in the supplied jGRASP template](Main-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out Main.java
java -cp out Main
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Verified output

```text
Source ID: 101
Source Name: Solar Panel
Energy Generated: 4000.0 kWh
Efficiency: 80.0%

Source ID: 102
Source Name: Wind Turbine
Energy Generated: 6400.0 kWh
Efficiency: 80.0%
```
