
import java.util.Random;
import java.util.Scanner;

public class test32 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入任意字符串打乱内容");
        String str = sc.next();//abcd
        Random r = new Random();
        char[] arr = str.toCharArray();//['a','b','c','d']
        // Fisher-Yates 洗牌算法
        for (int i = arr.length - 1; i > 0; i--) {
            int R = r.nextInt(i + 1); // 生成 0 到 i 之间的随机索引
            // 交换 arr[i] 和 arr[R]
            char temp = arr[i];
            arr[i] = arr[R];
            arr[R] = temp;
        }
        String result = new String(arr);
        System.out.println(result);
    }
}
