public class test23 {
    public static void main(String[] args) {
        int a[] = {8,3,4,6};
        int b = 0;
        int c = a.length - 1; 
        for (int i = 0; i < a.length; i++) {
            if (i < a.length / 2) {
                b = a[i];
                a[i] = a[c];
                a[c] = b;
                c--;
            }
        }
        for (int i = 0; i < a.length; i++) {
            a[i] = a[i] + 5;
            if (a[i] > 10) {
                a[i] = a[i] - 10;
            }
            System.out.print(a[i] + " ");
        }
        int d = 0;
        for (int i = 0; i < a.length; i++) {
            d = d * 10 + a[i];
        }
        System.out.println(d);
    }
}