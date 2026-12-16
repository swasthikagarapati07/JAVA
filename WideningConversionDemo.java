public class WideningConversionDemo {
    public static void main(String[] args) {
        byte byteVal = 42;
        short shortVal = byteVal;
        int intVal = shortVal;
        long longVal = intVal;
        float floatVal = longVal;
        double doubleVal = floatVal;

        System.out.println("byte   : " + byteVal);
        System.out.println("short  : " + shortVal);
        System.out.println("int    : " + intVal);
        System.out.println("long   : " + longVal);
        System.out.println("float  : " + floatVal);
        System.out.println("double : " + doubleVal);
    }
}