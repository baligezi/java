public class try1 {
    public static void main(String[] args) {
        int a = 10;
        int b = 10;
        boolean c = ++a < 5 && ++b < 5;
        System.out.println(c);//false
        System.out.println(a);//11
        System.out.println(b);//10
    }
}