import java.util.Scanner;
public class math4 {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34;1m请输入被除数\u001B[0m");
        int bcs = sc.nextInt();
        System.out.println("\u001B[34;1m请输入除数\u001B[0m");
        int cs = sc.nextInt();
        int count = 0;
        while (bcs >= cs) {
            bcs = bcs - cs;
            count++;
        }
        System.out.println("\u001B[34;1m该算式商为\u001B[0m" + count);
        System.out.println("\u001B[34;1m该算式余数为\u001B[0m" + bcs);
    }
}
