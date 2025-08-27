//要求票需要1~100且奇数坐左边偶数坐右边
import java.util.Scanner;
public class test4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34;1m请输入座号\u001B[0m");
        int sit = sc.nextInt();
        if (sit > 100 | sit < 0) {
            System.out.println("\u001B[33;1m假的bro\u001B[0m");
        }else{
        if (sit % 2 ==0) {
            System.out.println("\u001B[35;1mok坐右边\u001B[0m");//偶数时
        }else{
            System.out.println("\u001B[35;1mok坐左边\u001B[0m");//奇数时
        }}
    }
}