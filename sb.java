import java.util.Scanner;
public class sb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[33;1m请输入第一个和尚的身高\u001B[0m");
        int h1 = sc.nextInt();
        System.out.println("\u001B[33;1m请输入第二个和尚的身高\u001B[0m");
        int h2 = sc.nextInt();
        System.out.println("\u001B[33;1m请输入第三个和尚的身高\u001B[0m");
        int h3 = sc.nextInt();
        int result = h1 > h2 ? h1 : h2;
        result = result > h3 ? result : h3;
        System.out.println( );
        System.out.println( );
        System.out.println( );
        System.out.println( );
        System.out.println( );
        System.out.println( );
        System.out.println(result + "\u001B[34;1m的身高最高\u001B[0m");
        if (h1 > 2) {
            System.out.println("sb");
        }
    }
}