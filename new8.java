
import java.util.Scanner;

public class new8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[32;1m请输入小写字母\u001B[0m");
        String little = sc.nextLine();
        new8n n = new new8n(little);
        System.out.println(n.getZm());

    }
}
