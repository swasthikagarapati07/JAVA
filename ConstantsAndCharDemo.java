public class ConstantsAndCharDemo {
    public static void main(String[] args) {
        final double PI = 3.141592653589793;
        double radius = 7.0;
        char letter = 'J';

        double area = PI * radius * radius;
        double circumference = 2 * PI * radius;
        int asciiValue = letter;

        System.out.println("Radius: " + radius);
        System.out.println("Area of Circle: " + area);
        System.out.println("Circumference: " + circumference);
        System.out.println("ASCII of '" + letter + "': " + asciiValue);
    }
}