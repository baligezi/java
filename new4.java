
/*需求：
        定义方法实现随机产生一个5位的验证码
        验证码格式：
        长度为5
        前四位是大写字母或者小写字母
        最后一位是数字*/
//1方法：
//在以后如果我们要在一堆没有什么规律的数据中随机抽取
//可以先把这些数据放到数组当中
//再随机抽取一个索引
import java.util.Random;

public class new4 {

    public static void main(String[] args) {
        //分析：
        //1.大写字母和小写字母都放到数组当中
        char array[] = new char[52];
        Random r = new Random();
        System.out.println("\u001B[31;1m您的验证码为");
        for (int i = 0; i < array.length; i++) {
            if (i < 26) {
                array[i] = (char) (97 + i);//小写
            } else {
                array[i] = (char) (65 + i - 26);//大写
            }
        }
        //2.随机抽取4次
        for (int i = 0; i < 5; i++) {
            if (i < 4) {
                int sjs = r.nextInt(0, 53);
                System.out.print(array[sjs]);
            } else {
                //3.随机抽取一个数字0~9
                int sz = r.nextInt(0, 10);
                System.out.print(sz + "\u001B[0m");
            }
        }
    }
}
