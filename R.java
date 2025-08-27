import java.util.Random;
import java.util.Scanner;
public class R {
    public static void main(String[] args) {
        Random r = new Random ();
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[35;1m请输入想要的最小随机数\u001B[0m");
        int a = sc.nextInt();
        System.out.println("\u001B[35;1m请输入想要的最大随机数\u001B[0m");
        int b = sc.nextInt();
        int c =1 + r.nextInt(--a,b);
        System.out.println("\u001B[34;1m"+ ++a + "到" + b + "的随机数为" + "\u001B[31;1m" + c + "\u001B[0m");

    }
}
