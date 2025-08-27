import java.util.Scanner;
public class test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34;1m请输入你现在身上有多少钱\u001B[0m");
        int money = sc.nextInt();
        if (money >= 50) {
            System.out.println( );
            System.out.println( );
            System.out.println( );
            System.out.println( );
            System.out.println( );
            System.out.println("\u001B[35;1mok你可以去吃疯狂星期四了\u001B[0m");
        }else{
            System.out.println( );
            System.out.println( );
            System.out.println( );
            System.out.println( );
            System.out.println( );
            System.out.println("\u001B[35;1mok喝西北风比较划算\u001B[0m");
        }

    }
}