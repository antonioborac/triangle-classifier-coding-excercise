# Coding Exercise: Triangle Classifier

## Objective

Create a production-ready, executable Java application that classifies a triangle based on its side lengths.

## Requirements

- **Input:** Accept three numbers representing the side lengths of a triangle.
- **Output:** For a valid triangle, print exactly one of the following labels: `Equilateral`, `Isosceles`, or `Scalene`.

## Build and run

From the project directory, compile with a JDK (Java 8 or newer) and run:

```sh
mkdir -p out
javac -d out Main.java TriangleClassifier.java TriangleClassifierTest.java
java -cp out Main 3 4 5
```

This prints `Scalene`. Supply exactly three positive finite lengths, interpreted as Java doubles.
Valid triangles print `Equilateral`, `Isosceles`, or `Scalene` to stdout and exit with status 0.
Invalid input, including a degenerate triangle, prints an error to stderr and exits with status 1.

## Tests

After compiling, run the classifier tests:

```sh
java -cp out TriangleClassifierTest
```
