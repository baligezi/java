
import java.util.Scanner;

public class test18 {

    /*机票价格按照淡季旺季、头等舱和经济舱收费、输入机票原价、月份和头等舱或经济舱。
按照如下规则计算机票价格：旺季（5-10月）头等舱9折，经济舱8.5折，淡季（11月到来年4月）头等舱7折，经济舱6.5折。*/
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[35;1m请告诉我当前月份(5-10为旺季,11月-4月为淡季)\u001B[0m");
        int a = sc.nextInt();
        if (a > 12 || a < 1) {
            System.out.println("\u001B[31;1m未来战士都来了\u001B[0m");
            System.exit(1);
        }
        System.out.println("\u001B[35;1m请告诉我您机票的价格\u001B[0m");
        int b = sc.nextInt();
        if (b < 0) {
            System.out.println("\u001B[31;1m666拼少少拼的\u001B[0m");
            System.exit(1);
        }
        System.out.println("\u001B[35;1m请告诉我您是头等舱还是经济舱\u001B[0m");
        String c = sc.next();
        String tdc = "tdc";
        String jjc = "jjc";
        if (!c.equals(tdc) && !c.equals(jjc)) {
            System.out.println("\u001B[31;1m妈的你诗人啊,从我家里出去\u001B[0m");
            System.exit(1);
        }
        double d = 0;
        double sum = 0;
        if ((a >= 5 && a <= 10) && (c.equals(tdc) || c.equals(jjc))) {
            if (c.equals(tdc)) {
                d = 0.9;
            } else if (c.equals(jjc)) {
                d = 0.85;
            }
            sum = d * b;
            System.out.println("\u001B[35;1m好的由于您是在" + a + "月买的" + c + "故这边为您打" + d + "折,总价为" + sum + "\u001B[0m");
        }
        if ((a < 5 || a > 10) && (c.equals(tdc) || c.equals(jjc))) {
            if (c.equals(tdc)) {
                d = 0.7;
            } else if (c.equals(jjc)) {
                d = 0.65;
            }
            sum = d * b;
            System.out.println("\u001B[35;1m好的由于您是在" + a + "月买的" + c + "故这边为您打" + d + "折,总价为" + sum + "\u001B[0m");
        }
    }
}
