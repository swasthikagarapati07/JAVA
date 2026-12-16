public class CliSumAverage {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide one or more integers as command line arguments.");
            return;
        }

        int sum = 0;
        for (String arg : args) {
            sum += Integer.parseInt(arg);
        }

        double average = (double) sum / args.length;
        System.out.println("Sum     : " + sum);
        System.out.println("Average : " + average);
    }
}