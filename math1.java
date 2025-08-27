import java.util.Scanner;
        public class math1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
                System.out.println("\u001B[31;1m请输入六位数\u001B[0m");
        int n = sc.nextInt();
        //2.获取个位，十位，百位
        //公式:
        //个位:数字 % 10
        //十位:数字 / 10 % 10
        //百位:数字 / 10 / 10 % 10
        //..
        int g = n % 10;
        int h = n / 10 %10;
        int m = n /10 /10 % 10;
        int s = n /10 /10 /10 % 10;
        int t = n /10 /10 /10 /10 % 10;
        int u = n /10 /10 /10 /10 /10 % 10;
        String a = "\u001B[32;1m个位数是:\u001B[0m";
        String b = "\u001B[32;1m十位数是:\u001B[0m";
        String c = "\u001B[32;1m百位数是:\u001B[0m";
        String d = "\u001B[32;1m千位数是:\u001B[0m";
        String e = "\u001B[32;1m万位数是:\u001B[0m";
        String f = "\u001B[32;1m十万位数是:\u001B[0m";
        System.out.println(a + g);
        System.out.println(b + h);
        System.out.println(c + m);
        System.out.println(d + s);
        System.out.println(e + t);
        System.out.println(f + u);


    }
}