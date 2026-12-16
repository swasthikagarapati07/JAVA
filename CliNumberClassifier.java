public class CliNumberClassifier {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Pass integers via command line, e.g.: java CliNumberClassifier 5 -2 0 10");
            return;
        }

        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;

        for (String s : args) {
            int num = Integer.parseInt(s);
            if (num > 0) {
                System.out.println(num + " -> Positive");
                positiveCount++;
            } else if (num < 0) {
                System.out.println(num + " -> Negative");
                negativeCount++;
            } else {
                System.out.println(num + " -> Zero");
                zeroCount++;
            }
        }

        System.out.println("Summary -> Positive: " + positiveCount
                + ", Negative: " + negativeCount
                + ", Zero: " + zeroCount);
    }
}