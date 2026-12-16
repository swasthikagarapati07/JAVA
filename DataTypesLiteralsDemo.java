public class DataTypesLiteralsDemo {
    public static void main(String[] args) {
        byte b = 100;
        short s = 32000;
        int i = 1_500_000;
        long l = 90_000_000L;
        float f = 12.5f;
        double d = 99.999;
        char grade = 'A';
        boolean isJavaFun = true;

        System.out.println("byte: " + b + ", short: " + s + ", int: " + i + ", long: " + l);
        System.out.println("float: " + f + ", double: " + d + ", char: " + grade + ", boolean: " + isJavaFun);
    }
}