
import java.util.Scanner;

public class phtwot {

    public static void main(String[] args) {
        phtwo[] p = new phtwo[3];
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for (int i = 0; i < p.length; i++) {
            phtwo pc = new phtwo();
            System.out.println("请输入汽车品牌");
            String name = sc.next();
            pc.setName(name);
            System.out.println("请录入价格");
            int money = sc.nextInt();
            pc.setMoney(money);
            System.out.println("请录入颜色");
            String color = sc.next();
            pc.setColor(color);
            p[i] = pc;
            sum = sum + pc.getMoney();
        }
        for (int i = 0; i < p.length; i++) {
            phtwo phtwo = p[i];
            System.out.println("\u001B[34m" + phtwo.getName() + "," + phtwo.getMoney() + "," + phtwo.getColor() + "\u001B[0m");
        }
        double a = sum / p.length;
        System.out.printf("3部手机的平均价格是%s", a);
    }
}
