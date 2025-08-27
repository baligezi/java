
import java.util.ArrayList;
import java.util.Scanner;

public class test353 {

    public static void main(String[] args) {
        ArrayList<test351> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            test351 love = new test351();
            System.out.println("\u001B[34m输入心上之人名称\u001B[0m");
            String wife = sc.next();
            System.out.println("\u001B[34m输入心上之人年龄\u001B[0m");
            int age = sc.nextInt();
            love.setName(wife);
            love.setAge(age);
            list.add(love);
        }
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
