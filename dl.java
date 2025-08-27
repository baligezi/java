
import java.util.Scanner;

public class dl {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String rusername = "baligezi";
        String rpassword = "yh12345";
        for (int i = 0; i < 3; i++) {
            System.out.println("\u001B[34m请输入用户名\u001B[0m");
            String username = sc.next();
            System.out.println("\u001B[34m请输入密码\u001B[0m");
            String password = sc.next();
            if (username.equals(rusername) && password.equals(rpassword)) {
                System.out.println("\u001B[32m登录成功 欢迎回来罗德岛 博士\u001B[0m");
                break;
            } else {
                System.out.println("\u001B[31m登录失败 账号或密码有误,剩下" + (2 - i) + "次机会\u001B[0m");
            }
        }
        System.out.println("\u001B[31m鉴于您多次登录失败账号将被维什戴尔拿去注册丰川集团(\u001B[0m");
    }
}
