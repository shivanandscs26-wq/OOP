# Student Records

Create a Student class with USN and Name, methods to accept/display details, and multiple Student objects.

## Source code

- [StudentTestt.java](StudentTestt.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Student Records: code and output in the supplied jGRASP template](StudentTestt-jgrasp-01.png)

![Student Records: code and output in the supplied jGRASP template](StudentTestt-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out StudentTestt.java
java -cp out StudentTestt
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Sample input

```text
2
1BM26CS001
Ananya Rao
1BM26CS002
Rohan Kumar
```

### Verified output

```text
Enter number of students:
Student 1
Enter USN (1 to 10 characters):
Enter name:
Student 2
Enter USN (1 to 10 characters):
Enter name:
--- Student Details ---
USN: 1BM26CS001 | Name: Ananya Rao
USN: 1BM26CS002 | Name: Rohan Kumar
```
