# Ten String Operations on Email Addresses

Perform length, username/domain extraction, domain comparison, lowercase, prefix/suffix, domain replacement, contains, trim, and equalsIgnoreCase operations. Leading/trailing spaces are removed before checks; operation 1 reports the original input length.

## Source code

- [EmailOperations.java](EmailOperations.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Ten String Operations on Email Addresses: code and output in the supplied jGRASP template](EmailOperations-jgrasp-01.png)

![Ten String Operations on Email Addresses: code and output in the supplied jGRASP template](EmailOperations-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out EmailOperations.java
java -cp out EmailOperations
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Sample input

Add two spaces before and after the first email address to reproduce the whitespace-trimming example. The exact input is also in [input.txt](input.txt).

```text
STUDENT@BMSCE.AC.IN
STU
STUDENT
student@bmsce.ac.in
```

### Verified output

```text
Enter student email address:
Enter prefix to check:
Enter text to search for:
Enter second email for comparison:
1. Original length: 23
2. Username: STUDENT
3. Domain: BMSCE.AC.IN
   Institution domain: true
4. Lowercase: student@bmsce.ac.in
5. Starts with prefix: true
6. Ends with institution domain: true
7. Updated domain: STUDENT@cse.bmsce.ac.in
8. Contains text: true
9. Trimmed: [STUDENT@BMSCE.AC.IN]
10. Equal ignoring case: true
```
