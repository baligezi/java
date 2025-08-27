
public class new3 {

    public static void main(String[] args) {
        //判断101～200之间有多少个素数，并除数所有素数
        //思路一：2～99
        //定义变量i，赋值100
        //判断i是否为质数
        //外循环：遍历101~200这个范围，依次得到这个范围之内的每一个数字
        int count = 0;
        for (int i = 101; i <= 200; i++) {
            //i 一次表示循环中的每一个数字;
            //继续判断i是否为1质数;
            boolean flag = true;
            for (int j = 2; j < i; j++) {
                //j 表示2~99间的每个数
                if (i % j == 0) {
                    flag = false;
                    //跳出单层循环，内循环
                    break;
                }
            }
            if (flag) {
                System.out.println("\u001B[34,1m当前" + i + "是一个质数\u001B[0m");
                count++;
            }
        }
        System.out.println("一共有" + count + "个质数");
    }
}
