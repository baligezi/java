
import java.util.Scanner;

public class jcq {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34m请输入ob一串字母\u001B[0m");
        String sb = sc.next();
        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;
        for (int i = 0; i < sb.length(); i++) {
            char Q = sb.charAt(i);
            if (Q >= 'a' && Q <= 'z') {
                a++;
            } else if (Q >= 'A' && Q <= 'Z') {
                b++;
            } else if (Q >= 48 && Q <= 57) {
                c++;
            } else {
                d++;
            }
        }
        System.out.println("\u001B[34m小写字母有" + a + "个\u001B[0m");
        System.out.println("\u001B[34m大写字母有" + b + "个\u001B[0m");
        System.out.println("\u001B[34m数字有" + c + "个\u001B[0m");
        System.out.println("\u001B[34m其余符号有" + d + "个\u001B[0m");
    }
}
