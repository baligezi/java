
import java.util.Scanner;

public class test25 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34m请输入文本\u001B[0m");
        String text = sc.next();
        String b = sb(text);
        System.out.println(b);
    }

    public static String sb(String text) {
        char a[] = new char[text.length()];
        String r = "[";
        for (int i = 0; i < text.length(); i++) {
            a[i] = text.charAt(i);
            if (i == text.length() - 1) {
                r = r + a[i];
            } else {
                r = r + a[i] + ",";
            }

        }
        r = r + "]";
        return r;
    }
}
