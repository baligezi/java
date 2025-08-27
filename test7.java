import java.util.Scanner;
public class test7 {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        /*核心思路:把数字倒过来跟原来的数字进行比较
            1.定义数字*/
        System.out.println("\u001B[34;1m请输入任意整数\u001B[0m");
        int x = sc.nextInt();
        int ax = x;
        int num = 0;
        //2.利用循环开始
        while (x != 0){
            //从右往左获取每一位数字
            int g = x % 10;
            //修改一下x记录的值
            x = x / 10;
            //把当前获取到的数字拼接到最右边
            num = num * 10 + g;
        }
        System.out.println(num);//倒装的int x
        System.out.println(x);//0
        System.out.println(num == ax);
    }
}
