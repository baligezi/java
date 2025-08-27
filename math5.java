import java.util.Scanner;
public class math5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("\u001B[34;1m请输入大于等于2的数字\u001B[0m");
        int a = sc.nextInt();
        int b = 0;
        if (a < 2) {
            System.out.println("\u001B[31;1m不合法捏\u001B[0m");
        }else{
            for (int i = 1;;i++) {
                b = i * i;
                if (a == b){
                    System.out.println(a + "\u001B[35;1m的平方根是\u001B[0m" + i);
                    break;
                }else if (b > a){
                    System.out.println(a + "\u001B[35;1m的平方根是在\u001B[0m" + (i-1) + "~" + i + "\u001B[35;1m之间\u001B[0m");
                    break;
                }    
            }
        }
    }
}