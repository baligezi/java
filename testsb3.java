
import java.util.Scanner;

public class testsb3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34m请输入字符串我判断对不对称\u001B[0m");
        String str = sc.next();
        String strr = new StringBuilder().append(str).reverse().toString();
        System.out.println(str);
        System.out.println(strr);
        if (str.equals(strr)) {
            System.out.println("\u001B[32m对的对的对的\u001B[0m");
        } else {
            System.out.println("\u001B[31m不对不对不对\u001B[0m");
        }
    }
}
