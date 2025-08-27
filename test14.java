
public class test14 {

    public static void main(String[] args) {
        com(1, 2);
        com((byte) 1, (byte) 2);

        //or
        long a = 10;
        long b = 20;
        com(a, b);
    }

    public static void com(int a, int b) {
        System.out.println("int");
        System.out.println(a == b);
    }

    public static void com(byte a, byte b) {
        System.out.println("byte");
        System.out.println(a == b);
    }

    public static void com(short a, short b) {
        System.out.println("short");
        System.out.println(a == b);
    }

    public static void com(long a, long b) {
        System.out.println("long");
        System.out.println(a == b);
    }
}
