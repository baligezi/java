import java.util.Random;
public class test11 {
    public static void main(String[] args) {
        Random r = new Random();
        int a[] = {1,2,3,4,5};
        for (int i = 0; i < a.length; i++) {
            int b = r.nextInt(a.length);
            int c = a[i];
            a[i] = a[b];
            a[b] = c;
        }
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }   
    }
}