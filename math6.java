import java.util.Scanner;
public class math6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[36;1m请输入整数\u001B[0m");
        int a = sc.nextInt();
        for (int i = 2; i < a; i++) {
            if (a % i == 0 && a != i) {
                System.out.println("\u001B[35;1m该数不是质数\u001B[0m");
                break;
            }else{
                System.out.println("\u001B[35;1m该数是质数\u001B[0m");
                break;
            }
        }
    } 
}
