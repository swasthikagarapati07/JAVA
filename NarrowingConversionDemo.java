public class NarrowingConversionDemo {
    public static void main(String[] args) {
        double price = 199.95;
        int wholePrice = (int) price; // Truncates .95 -> 199

        int largeNum = 130;
        byte wrappedByte = (byte) largeNum; // Wraps around byte range (-128 to 127) -> -126

        System.out.println("Original double : " + price);
        System.out.println("Casted int      : " + wholePrice);
        System.out.println("Original int    : " + largeNum);
        System.out.println("Casted byte     : " + wrappedByte);
    }
}