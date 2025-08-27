
public class test17 {

    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] Ssb = sb(a, 3, 7);
        for (int i = 0; i < Ssb.length; i++) {
            System.out.println(Ssb[i]);
        }

    }

    public static int[] sb(int a[], int b, int c) {
        int[] aa = new int[c - b];
        int d = 0;
        for (int i = b; i < c; i++) {
            aa[d] = a[i];
            d++;
        }
        return aa;
    }
}
