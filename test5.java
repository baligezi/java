/*
根据不同的分数送不同的礼物。
如果是95~100分，送自行车- .辆
如果是90-94分，游乐场玩一天
如果是80-89分，送变形金刚一- 个。
如果是80分，楼一顿。*/
import java.util.Scanner;
public class test5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34;1m请输入分数\u001B[0m");
        int score = sc.nextInt();
        if (score >= 0 && score <= 100) {
        if (score >= 95 && score <= 100) {
            System.out.println("\u001B[35;1m自行车\u001B[0m");
        }else if (score >= 90 && score <= 94) {
            System.out.println("\u001B[35;1m游乐园\u001B[0m");
        }else if (score >= 80 && score <= 89) {
            System.out.println("\u001B[35;1mmonkey brother*1\u001B[0m");
        }else {
            System.out.println("\u001B[35;1m挨打\u001B[0m");
        }}else {
            System.out.println("\u001B[35;1m成绩不合法说是\u001B[0m");
        }



    }
}