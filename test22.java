//解码
public class test22 {
    public static void main(String[] args) {
        int a = 123;
        int b = 0;
        int d = a;
        while (a != 0) {
            a = a / 10;
            b++;
        }
        int c[] = new int[b];
        int e = c.length - 1;
        while (d !=0) {
            int f = d % 10;
            d = d / 10;
            c[e] = f;
            e--;
        }
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}