public class TriangleClassifierTest {

    public static void main(String[] args) {
        equilateralTrianglesAreClassifiedCorrectly();
        isoscelesTrianglesAreClassifiedCorrectly();
        scaleneTrianglesAreClassifiedCorrectly();
        invalidTriangleInequalitiesAreRejected();
        nonPositiveSidesAreRejected();
        nonFiniteSidesAreRejected();

        System.out.println("All TriangleClassifier tests passed.");
    }

    private static void equilateralTrianglesAreClassifiedCorrectly() {
        assertClassification("Equilateral", 3, 3, 3);
    }

    private static void isoscelesTrianglesAreClassifiedCorrectly() {
        assertClassification("Isosceles", 3, 3, 4);
        assertClassification("Isosceles", 3, 4, 3);
        assertClassification("Isosceles", 4, 3, 3);
        assertClassification("Isosceles", 1, 1e16, 1e16);
    }

    private static void scaleneTrianglesAreClassifiedCorrectly() {
        assertClassification("Scalene", 3, 4, 5);
        assertClassification("Scalene", 5, 3, 4);
        assertClassification("Scalene", 4, 5, 3);
    }

    private static void invalidTriangleInequalitiesAreRejected() {
        assertRejected("Not a triangle!", 1, 2, 3);
        assertRejected("Not a triangle!", 1, 2, 4);
    }

    private static void nonPositiveSidesAreRejected() {
        assertRejected("Each side must be a positive finite number!", 0, 3, 3);
        assertRejected("Each side must be a positive finite number!", -1, 3, 3);
    }

    private static void nonFiniteSidesAreRejected() {
        assertRejected("Each side must be a positive finite number!", Double.NaN, 3, 3);
        assertRejected("Each side must be a positive finite number!", Double.POSITIVE_INFINITY, 3, 3);
        assertRejected("Each side must be a positive finite number!", 3, 3, Double.NEGATIVE_INFINITY);
    }

    private static void assertRejected(String expectedMessage, double a, double b, double c) {
        try {
            TriangleClassifier.classify(a, b, c);
        } catch (IllegalArgumentException e) {
            if (!expectedMessage.equals(e.getMessage())) {
                throw new AssertionError("Expected: " + expectedMessage, e);
            }
            return;
        }
        throw new AssertionError("Expected rejection for sides " + a + ", " + b + ", " + c);
    }

    private static void assertClassification(String expected, double a, double b, double c) {
        String actual = TriangleClassifier.classify(a, b, c);
        if (!expected.equals(actual)) {
            throw new AssertionError(
                    "Expected '" + expected + "' for sides " + a + ", " + b + ", " + c
                            + " but got '" + actual + "'");
        }
    }
}
