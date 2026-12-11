# Hospital Patient Records Using Generics

Use PatientRecord<T1,T2>, addRecord/displayRecord and BufferedReader. As specified, both records use <String,String>: an alphanumeric ID and a numeric ID entered as a String (preserving leading zeroes).

## Source code

- [HospitalDemo.java](HospitalDemo.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Hospital Patient Records Using Generics: code and output in the supplied jGRASP template](HospitalDemo-jgrasp-01.png)

![Hospital Patient Records Using Generics: code and output in the supplied jGRASP template](HospitalDemo-jgrasp-02.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out HospitalDemo.java
java -cp out HospitalDemo
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Sample input

```text
PAT101
Dr. Rao
00234
Dr. Shah
```

### Verified output

```text
Enter alphanumeric patient ID:
Enter assigned doctor:
Enter numeric patient ID (stored as String):
Enter assigned doctor:
--- Hospital Patient Records ---
Patient ID: PAT101 | Doctor: Dr. Rao
Patient ID: 00234 | Doctor: Dr. Shah
```
