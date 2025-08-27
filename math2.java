public class math2 {
    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;
        byte c = (byte) (a + b);
        // (byte)b1 + b2强转的是b1，并不是最终的结果
        System.out.println(c);
    }
}