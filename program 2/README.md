# Book Records and Method Overloading

Use a constructor, overloaded search by ID/title, a method returning the costlier Book, and a static count of created books.

## Source code

- [BookDemo.java](BookDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Book Records and Method Overloading: code and output in the supplied jGRASP template](BookDemo-jgrasp-01.png)

![Book Records and Method Overloading: code and output in the supplied jGRASP template](BookDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out BookDemo.java
java -cp out BookDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Verified output

```text
--- All Books ---
101 | Java Basics | A. Rao | Rs. 450.00
102 | OOP with Java | R. Kumar | Rs. 650.00
103 | Java Practice | M. Shah | Rs. 500.00
--- Search by ID: 102 ---
102 | OOP with Java | R. Kumar | Rs. 650.00
--- Search by title: java basics ---
101 | Java Basics | A. Rao | Rs. 450.00
ID 999 matches first book: false
--- Costlier of first and second ---
102 | OOP with Java | R. Kumar | Rs. 650.00
Total books created: 3
```
