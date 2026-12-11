# Online Examination Results with Enum and Autoboxing

Use Result enum PASS/FAIL/ABSENT, Student USN/name/marks/status, Integer storage and boxing/unboxing. Marks >=40 pass; below 40 fail; -1 absent.

## Source code

- [ResultDemo.java](ResultDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Online Examination Results with Enum and Autoboxing: code and output in the supplied jGRASP template](ResultDemo-jgrasp-01.png)

![Online Examination Results with Enum and Autoboxing: code and output in the supplied jGRASP template](ResultDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out ResultDemo.java
java -cp out ResultDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Sample input

```text
3
1BM26CS001
Ananya
40
1BM26CS002
Rohan
39
1BM26CS003
Meera
-1
```

### Verified output

```text
Enter number of students:
Enter USN, name, marks on separate lines:
Enter USN, name, marks on separate lines:
Enter USN, name, marks on separate lines:
--- Examination Results ---
1BM26CS001 | Ananya | Marks: 40 | Result: PASS
1BM26CS002 | Rohan | Marks: 39 | Result: FAIL
1BM26CS003 | Meera | Marks: -1 | Result: ABSENT
```
