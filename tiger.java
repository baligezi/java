import java.util.Scanner;
public class tiger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[33;1m请输入老虎1的重量\u001B[0m");
        int t1 = sc.nextInt();
        System.out.println("\u001B[33;1m请输入老虎2的重量\u001B[0m");
        int t2 = sc.nextInt();
        String result = t1 > t2 ? "\u001B[34;1m第一只老虎更重\u001B[0m" : "\u001B[34;1m第二只老虎更重\u001B[0m";
        System.out.println(result);
    }
}