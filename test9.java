import java.util.Random;
public class test9 {
    public static void main(String[] args) {
        Random R = new Random();
        int []b = new int[10]; 
        int c = 0;
        for (int i = 0; i < b.length;i++) {
            int a = R.nextInt(0,100);
            System.out.print(a + " ");
            c = c + a;
            b[i] = a;
        }
        System.out.println("\u001B[34;1m数据的和是" + c + "\u001B[34;0m");
        int d = c / b.length;
        System.out.println("\u001B[34;1m数据的平均数是" + d + "\u001B[34;0m");
        int f = 0;
        for (int e = 0; e < b.length; e++) {
            int g = b[e];
            if (g > d) {
                f++;
            }
        }
        System.out.println("\u001B[34;1m数据中大于平均数的有" + f + "个\u001B[34;0m");
    }
}
