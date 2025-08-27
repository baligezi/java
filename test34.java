
import java.util.ArrayList;

public class test34 {

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
//2.添加元素
        list.add("\u001B[31m维什戴尔\u001B[0m");
        list.add("\u001B[33m拉普兰德\u001B[0m");
        list.add("\u001B[34mmonika\u001B[0m");
        list.add("\u001B[32m古明地恋\u001B[0m");
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if (i == list.size() - 1) {
                System.out.print(list.get(i));
            } else {
                System.out.print(list.get(i) + ",");
            }
        }
        System.out.println("]");
    }
}
