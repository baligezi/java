
import java.util.Scanner;

public class test27 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[31m请输入金额 最高为7位数\u001B[0m");
        int je = sc.nextInt();
        if (je <= 0 || je > 9999999) {
            System.out.println("\u001B[31;1m发生未知错误\u001B[0m");
            System.exit(je);
        }
        String[] d = sz(je);
        //System.out.printf("\u001B[34m%s百万%s十万%s万%s千%s百%s十%s", d[6], d[5], d[4], d[3], d[2], d[1], d[0] + "\u001B[0m");
        String[] nm = {"百万", "十万", "万", "千", "百", "十", "元"};
        int j = d.length - 1;
        String ew = "";
        for (int i = 0; i < d.length; i++) {
            ew = ew + d[j] + nm[i];
            j--;
        }
        System.out.println("\u001B[31m" + ew + "\u001B[0m");

    }

    public static String[] sz(int je) {
        String money;
        String[] m = new String[7];
        for (int i = 0; i < 7; i++) {
            int sum = je % 10;
            switch (sum) {
                case 1:
                    money = "一";
                    break;
                case 2:
                    money = "二";
                    break;
                case 3:
                    money = "三";
                    break;
                case 4:
                    money = "四";
                    break;
                case 5:
                    money = "五";
                    break;
                case 6:
                    money = "六";
                    break;
                case 7:
                    money = "七";
                    break;
                case 8:
                    money = "八";
                    break;
                case 9:
                    money = "九";
                    break;
                default:
                    money = "零";
                    break;
            }
            m[i] = money;
            je = je / 10;
        }
        return m;
    }
}
