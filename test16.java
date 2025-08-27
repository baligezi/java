public class test16 {
    public static void main(String[] args) {
        int a[] = {2,3,8,6,7};
        sb(a);
    }
    public static int sb(int a[]) {
        int b = a[0];
        for (int i = 1; i < a.length; i++) {
            if (b < a[i]) {
                b = a[i];
            }
        }
        System.out.println(b);
        return b;
    }
}