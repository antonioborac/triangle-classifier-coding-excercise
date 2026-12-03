public class Main {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Three sides expected!");
            System.exit(1);
            return;
        }

        try {
            System.out.println(TriangleClassifier.classify(
                    Double.parseDouble(args[0]), Double.parseDouble(args[1]), Double.parseDouble(args[2])));
        } catch (NumberFormatException e) {
            System.err.println(TriangleClassifier.INVALID_SIDE);
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
