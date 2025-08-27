import java.util.Random;
public class test25a24 {
    public static void main(String[] args) {
        int a[] = {2233,114,514,666,999};
        Random r = new Random();
        for (int i = 0; i < a.length; i++) {
            int b = r.nextInt(a.length);
            int c = a[i];
            a[i] = a[b];
            a[b] = c;
        }
        for (int i = 0; i < a.length; i++) {
            System.out.println("\u001B[35;1m" + a[i] + "已被抽出\u001B[0m");
        }
    }
}