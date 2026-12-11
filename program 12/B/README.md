# Placement Registration Using ArrayList and HashMap

Store USN/name/branch/CGPA records in ArrayList and a HashMap keyed by USN. Register, search, remove from both collections, and display using Iterator.

## Source code

- [PlacementDemo.java](PlacementDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Placement Registration Using ArrayList and HashMap: code and output in the supplied jGRASP template](PlacementDemo-jgrasp-01.png)

![Placement Registration Using ArrayList and HashMap: code and output in the supplied jGRASP template](PlacementDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out PlacementDemo.java
java -cp out PlacementDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Verified output

```text
Registered: 1BM26CS001
Registered: 1BM26CS002
Already registered: 1BM26CS001
--- Registered Students (Iterator) ---
1BM26CS001 | Ananya | CSE | CGPA 8.75
1BM26CS002 | Rohan | CSE | CGPA 8.10
Total registered: 2
Found: 1BM26CS001 | Ananya | CSE | CGPA 8.75
Not found: UNKNOWN
Removed: 1BM26CS002
Not found: UNKNOWN
Not found: 1BM26CS002
--- Registered Students (Iterator) ---
1BM26CS001 | Ananya | CSE | CGPA 8.75
Total registered: 1
```
