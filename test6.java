import java.util.Scanner;
public class test6 {
    public static void main(String[] args) {
        /*键盘录入2个数字,表示一个范围,统计范围内能被3和5整除的数有多少 */
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34;1m请录入一个数字表示范围的开始\u001B[0m");
        int start = sc.nextInt();
        System.out.println("\u001B[34;1m请录入一个数字表示范围的结束\u001B[0m");
        int end = sc.nextInt();
        int count = 0;
        if (end < start) {
            System.out.println("\u001B[31;1m目标不合法\u001B[0m");
        }
        else{
            for (int i = start; i <=end; i++) {
                if (i % 3 == 0 && i % 5 ==0) {
                    count++;
                }
            }
            System.out.println("符合取值的数有" + count + "个");
        }
    }
}