
import java.util.ArrayList;

public class test352 {

    public static void main(String[] args) {
        ArrayList<test351> list = new ArrayList<>();
        test351 s1 = new test351("\u001B[31m维什戴尔\u001B[0m", 24);
        test351 s2 = new test351("\u001B[33m拉普兰德\u001B[0m", 26);
        test351 s3 = new test351("\u001B[34mmonika\u001B[0m", 18);
        test351 s4 = new test351("\u001B[32m古明地恋\u001B[0m", 20);
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            test351 stu = list.get(i);
            if (i == list.size() - 1) {
                System.out.print(stu.getName() + " " + stu.getAge() + "岁");
            } else {
                System.out.print(stu.getName() + " " + stu.getAge() + "岁,");
            }
        }
        System.out.println("]");
    }
}
