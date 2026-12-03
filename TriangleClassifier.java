
import java.util.Arrays;

public class TriangleClassifier {
    static final String INVALID_SIDE = "Each side must be a positive finite number!";

    public static String classify(double a, double b, double c) {
        if (!Double.isFinite(a) || !Double.isFinite(b) || !Double.isFinite(c)
                || a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException(INVALID_SIDE);
        }

        double[] sides = {a, b, c};
        Arrays.sort(sides);
        if (sides[0] <= sides[2] - sides[1]) {
            throw new IllegalArgumentException("Not a triangle!");
        }

        if (a == b && b == c) {
            return "Equilateral";
        }

        if (a == b || a == c || b == c) {
            return "Isosceles";
        }

        return "Scalene";
    }
    
}
