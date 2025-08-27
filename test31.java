
import java.util.Scanner;

public class test31 {

    /*给定两个字符串，A和B。
A的旋转操作就是将A最左边的字符移动到最右边。
例如,若A='abcde'，在移动一次之后结果就是'bcdea'。
如果在若干次调整操作之后，A能变成B，那么返回True。
如果不能匹配成功，则返回false */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\u001B[34m输入字符串A\u001B[0m");
        String zfc1 = sc.next();
        System.out.println("\u001B[34m输入字符串B\u001B[0m");
        String zfc2 = sc.next();
        boolean cnm = false;
        for (int i = 0; i < zfc2.length(); i++) {
            String zfc3 = zfc1 + zfc1;
            zfc3 = zfc3.substring(1, zfc3.length() - 2);
            zfc1 = zfc3;
            System.out.println(zfc1);
            if (zfc1.equals(zfc2)) {
                cnm = true;
                break;
            }
        }
        if (cnm) {
            System.out.println("\u001B[34m其中有一段一样\u001B[0m");
        } else {
            System.out.println("\u001B[34m都不一样\u001B[0m");
        }
    }
}


/*    //"ABC"
['A','B','C']
['B','C'，'A']
newString(字符数组);
char[] arr = str.toCharArray();
//拿到e索引上的字符
char first = arr[e];
//把剩余的字符依次往前挪一个位置
for (int i= 1; i < arr.length; i++){
arr[i- 1]= arr[i];
//把原来0索引上的字符放到最后一个索引
arr[arr.length- 1]= first;
//利用字符数组创建一个字符串对象
String result = new String(arr);
return result;
}*/
