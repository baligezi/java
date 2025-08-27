
import java.util.ArrayList;

public class test35 {

    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        ArrayList<Integer> age = new ArrayList<>();
//2.添加元素
        age.add(24);
        age.add(26);
        age.add(18);
        age.add(20);
        name.add("\u001B[31m维什戴尔\u001B[0m");
        name.add("\u001B[33m拉普兰德\u001B[0m");
        name.add("\u001B[34mmonika\u001B[0m");
        name.add("\u001B[32m古明地恋\u001B[0m");
        System.out.print("[");
        for (int i = 0; i < age.size(); i++) {
            if (i == age.size() - 1) {
                System.out.print(name.get(i) + " " + age.get(i) + "岁");
            } else {
                System.out.print(name.get(i) + " " + age.get(i) + "岁,");
            }
        }
        System.out.println("]");
    }
}
