//1.导包，找到Scanner这个类在哪
//书写要注意:要写在类定义的上面
import java.util.Scanner;

public class keyboard1 {
    public static void main(String[] args) {
//2.创建对象,表示要准备用Scanner这个类
        Scanner sc = new Scanner(System.in);
        String a = "\u001B[31;1;4m请输入bro\u001B[0m";
        String b = "\u001B[31;1;4m再输一次bro\u001B[0m";
        System.out.println(a);
//3.接收数据
//变量i记录键盘录入数据
        int i = sc.nextInt();
        System.out.println(i);
        System.out.println(b);
        int j = sc.nextInt();
        System.out.println(i + j);

    }
}