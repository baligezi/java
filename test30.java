
import java.util.Scanner;

public class test30 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34m输入数字字符串9位数\u001B[0m");
        String zfc = sc.next();
        if (!jc(zfc)) {
            System.out.println("\u001B[31mERROR\u001B[0m");
            System.exit(1);
        }
        String[] sb = sz(zfc);
        StringBuilder csb = new StringBuilder();
        csb.append("\u001B[34m[");
        for (int i = 0; i < zfc.length(); i++) {
            if (i == zfc.length() - 1) {
                csb.append(sb[i]);
            } else {
                csb.append(sb[i] + " ");
            }
        }
        csb.append("]\u001B[0m");
        System.out.println(csb.toString());
    }

    public static boolean jc(String zfc) {
        // 1. 长度是否为9
        if (zfc.length() > 9 || zfc.length() < 0) {
            return false;
        }
        // 2. 是否全为数字
        for (int i = 0; i < zfc.length(); i++) {
            char c = zfc.charAt(i);
            if (c < '0' || c > '9') { // 判断字符是否为数字
                return false;
            }
        }
        return true;
    }

    //转罗马
    public static String[] sz(String zfc) {
        String a1;
        String[] ab = new String[zfc.length()];
        for (int i = 0; i < zfc.length(); i++) {
            char c = zfc.charAt(i);
            switch (c) {
                case '1':
                    a1 = "I";
                    break;
                case '2':
                    a1 = "II";
                    break;
                case '3':
                    a1 = "III";
                    break;
                case '4':
                    a1 = "IV";
                    break;
                case '5':
                    a1 = "V";
                    break;
                case '6':
                    a1 = "VI";
                    break;
                case '7':
                    a1 = "VII";
                    break;
                case '8':
                    a1 = "VIII";
                    break;
                case '9':
                    a1 = "IX";
                    break;
                default:
                    a1 = " ";
                    break;
            }
            ab[i] = a1;
        }
        return ab;
    }
}
