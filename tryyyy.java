
import java.util.Random;

public class tryyyy {

    public static void main(String[] args) {
        int[] a = new int[2];
        Random r = new Random();
        for (int i = 0; i < a.length; i++) {
            int b = r.nextInt(a.length);
            System.out.println(b);
            if (i == a.length - 1) { //i != a.length
                System.out.println("sb");
            }
        }
    }
}
