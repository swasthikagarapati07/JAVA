public class CliGreeting {
    public static void main(String[] args) {
        System.out.println("Total arguments passed: " + args.length);

        if (args.length == 0) {
            System.out.println("Hello, Guest! Pass your name as a command line argument.");
        } else {
            System.out.println("Hello, " + args[0] + "! Welcome to Java.");
        }
    }
}