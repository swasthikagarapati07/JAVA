// Demonstrating Java source file structure and JVM runtime properties

public class JvmInfoDemo {
    public static void main(String[] args) {

        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("JVM Vendor: " + System.getProperty("java.vm.vendor"));
        System.out.println("OS Name: " + System.getProperty("os.name"));
        System.out.println("OS Arch: " + System.getProperty("os.arch"));

    }
}