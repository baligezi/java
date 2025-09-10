
import java.util.Random;

public class test24 {

    //a是人数,c是奖项,b是根据a人数出的随机数
    public static void main(String[] args) {
        Random r = new Random();
        int a[] = {1, 2, 3, 4, 5};
        int c[] = {'W', 114514, 648, 328, 6};
        for (int i = 0; i < a.length;) {
            int b = r.nextInt(a.length);
            a[i] = c[b];
            if (c[b] != 0) {
                System.out.println("\u001B[35;1m" + a[i] + "已被抽出\u001B[0m");
                i++;
                c[b] = 0;
            }
        }
    }
}
