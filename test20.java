
import java.util.Random;

public class test20 {

    //a的打分.sb是打出来的分的保留,b继承sb的数组,c是继承b的最大值,d是继承b的最小值
    public static void main(String[] args) {
        int[] b = sb();
        int c = max(b);
        int d = min(b);
        int sum = 0;
        for (int i = 0; i < b.length; i++) {
            sum = sum + b[i];
        }
        System.out.println("\u001B[34;1m除去最大值最小值的平均数为:" + (sum - c - d) / (b.length - 2) + "\u001B[0m");
    }

    //最大值
    public static int max(int[] b) {
        int max = b[0];
        for (int i = 0; i < b.length; i++) {
            if (b[i] > max);
            max = b[i];
        }
        return max;
    }

    //最小值
    public static int min(int[] b) {
        int min = b[0];
        for (int i = 0; i < b.length; i++) {
            if (b[i] < min);
            min = b[i];
        }
        return min;
    }

    //评分系统
    public static int[] sb() {
        int a[] = new int[6];
        Random r = new Random();
        for (int i = 0; i < a.length; i++) {
            int R = r.nextInt(0, 101);
            a[i] = R;
            System.out.print(a[i] + " ");
        }
        return a;
    }
}
