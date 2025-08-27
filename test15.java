public class test15 {
    public static void main(String[] args) {
        int a[] = {11,22,33,44,55};
        sb(a);
    }
    public static void sb(int a[]) {
        System.out.print("\u001B[35;1m[");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if (i == a.length - 1) {
                System.out.print("]\u001B[0m");
            }else{
                System.out.print(", ");
            }
        }
    }
}