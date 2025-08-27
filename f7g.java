import java.util.Scanner;
public class f7g {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[31;1m请输入1~100的任意数字\u001B[0m");
        int a = sc.nextInt();
        if (a > 100 || a <= 0) {
            System.out.println("\u001B[31;1m数字不合规\u001B[0m");
        }else{
            for (;a < 101;a++){
                if (a % 7 == 0 || a % 10 == 7 || a / 10 % 10 == 7)
                {
                    System.out.println("过");
                }else{
                    System.out.println(a);
                }
            }
        }
    }
}
