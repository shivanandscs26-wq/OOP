# Bus Route Management Using LinkedList

Use LinkedList to add stops at beginning/end/position, remove by name/position, search and display the route. Report success and missing stops. Positions are zero-based.

## Source code

- [BusRouteDemo.java](BusRouteDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Bus Route Management Using LinkedList: code and output in the supplied jGRASP template](BusRouteDemo-jgrasp-01.png)

![Bus Route Management Using LinkedList: code and output in the supplied jGRASP template](BusRouteDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out BusRouteDemo.java
java -cp out BusRouteDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Verified output

```text
--- Bus Route (zero-based positions) ---
Added at end: Majestic
Added at end: Jayanagar
Added at beginning: City Station
Added at index 2: Town Hall
Route: City Station -> Majestic -> Town Hall -> Jayanagar
Town Hall found at index 2
Stop not found: Airport
Removed: Town Hall
Removed at index 0: City Station
Stop not found: Airport
Invalid insertion position: 99
Invalid removal position: 99
Route: Majestic -> Jayanagar
```
