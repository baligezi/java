
import java.util.Random;

public class yzm {

    public static void main(String[] args) {
        char[] sb = new char[52];
        Random r = new Random();
        System.out.println("\u001B[36;1m您的验证码为:");
        for (int i = 0; i < sb.length; i++) {
            if (i < 26) {
                sb[i] = (char) (97 + i);//小写
            } else {
                sb[i] = (char) (65 + i - 26);//大写
            }
        }
        for (int i = 0; i < 6; i++) {
            int a = r.nextInt(0, 53);
            int b = r.nextInt(0, 10);
            if (i < 5) {
                System.out.print(sb[a]);
            } else {
                System.out.println(b + "\u001B[0m");
            }
        }
    }
}
