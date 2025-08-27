
import java.util.Scanner;

public class cartest {

    public static void main(String[] args) {
        car[] arr = new car[3];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            car c = new car();
            System.out.println("请输入汽车品牌");
            String name = sc.next();
            c.setName(name);
            System.out.println("请录入价格");
            int money = sc.nextInt();
            c.setMoney(money);
            System.out.println("请录入颜色");
            String color = sc.next();
            c.setColor(color);
            arr[i] = c;
        }
        for (int i = 0; i < arr.length; i++) {
            car car = arr[i];
            System.out.println("\u001B[34m" + car.getName() + "," + car.getMoney() + "," + car.getColor() + "\u001B[0m");
        }
    }
}
