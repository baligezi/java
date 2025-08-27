//加密
public class test21 {
    public static void main(String[] args) {
        int a[] = {1,9,8,3};
        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] + 5;
        }
        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] % 10;
            System.out.print(a[i] + " ");
        }
        int b = a.length - 1;
        int c = 0;
        System.out.println(" ");
        for (int i = 0; i < a.length; i++) {
            if (i < a.length / 2) {
                c = a[i];
                a[i] = a[b];
                a[b] = c;
                b--;
            }
        }
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        int d = 0;
        for (int i = 0; i < a.length; i++) {
            d = d * 10 + a[i];
        }
        System.out.println(d);
    }   
}