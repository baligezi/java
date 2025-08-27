
import java.util.Random;

public class test33 {

    public static void main(String[] args) {
        char[] sb = new char[52];
        Random r = new Random();
        System.out.println("\u001B[36;1m您的验证码为:");
        char[] yzm = new char[6];
        for (int i = 0; i < sb.length; i++) {
            if (i < 26) {
                sb[i] = (char) (97 + i);//小写
            } else {
                sb[i] = (char) (65 + i - 26);//大写
            }
        }
        for (int i = 0; i < yzm.length; i++) {
            int a = r.nextInt(0, 52);
            yzm[i] = sb[a];
        }
        int b = r.nextInt(10);
        int c = r.nextInt(yzm.length);
        yzm[c] = (char) (b + '0');
        for (int i = 0; i < yzm.length; i++) {
            System.out.print(yzm[i]);
        }
        System.out.println("\u001B[0m");
    }
}
