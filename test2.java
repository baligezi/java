import java.util.Scanner;
public class test2 {
    public static void main(String[] args) {
        System.out.println("\u001B[31;1m请输入整数\u001B[0m");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("\u001B[31;1m请再次输入整数\u001B[0m");
        int b = sc.nextInt();
        boolean c = a == 6 || b == 6 || (a + b) % 6 == 0;
        System.out.println(c);


    }
}