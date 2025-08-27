
import java.util.Scanner;

public class test28 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[32m请输入您的身份证\u001B[0m");
        String sfz = sc.next();
        if (sfz.length() != 18) {
            System.out.println("\u001B[31m身份证长度错误\u001B[0m");
            System.exit(1);
        }
        String years = sfz.substring(6, 10);
        String months = sfz.substring(10, 12);
        String days = sfz.substring(12, 14);
        char gender = sfz.charAt(16);
        int genders = gender - 48;
        String genderss;
        if (genders % 2 == 0) {
            genderss = "女";
        } else {
            genderss = "男";
        }
        System.out.println("\u001B[34m您的出生日期为" + years + "." + months + "." + days + "性别为" + genderss + "\u001B[0m");
    }
}
