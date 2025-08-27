import java.util.Scanner;
        public class test {
            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("\u001B[34;1m请输入一个0~10的整数\u001B[0m");
                int a = sc.nextInt();
                System.out.println("\u001B[34;1m请再次输入一个0~10的整数\u001B[0m");
                int b = sc.nextInt();
                System.out.println(a > b);
            }
        }