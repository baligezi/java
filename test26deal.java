
import java.util.Scanner;

public class test26deal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34m请输入文本\u001B[0m");
        String text = sc.next();
        String b = sb(text);
        System.out.println(b);
    }

    public static String sb(String text) {
        char a[] = new char[text.length()];
        int j = text.length() - 1;
        for (int i = 0; i < text.length() / 2; i++) {
            a[i] = text.charAt(j - i); // 从后往前赋值
            a[j - i] = text.charAt(i); // 从前往后赋值
        }

        // 处理奇数长度字符串的中间字符
        if (text.length() % 2 != 0) {
            a[text.length() / 2] = text.charAt(text.length() / 2);
        }

        return new String(a);
    }
}
