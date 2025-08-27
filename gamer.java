
public class gamer {

    public static void main(String[] args) {
        role r1 = new role("W", 100, 1);
        role r2 = new role("拉普兰德", 120, 1);
        boolean a = true;
        boolean b = true;
        while (true) {
            r1.attack(r2);
            r1.aa = 0;
            if (r2.getHealth() <= 60 && a) {
                System.out.println("\u001B[32;1m" + r2.getName() + "进行了变身\u001B[0m");
                r2 = new role("荒芜拉普兰德", 60, 3);
                r2.setssa(2);
                a = false;
            } else if (r2.getHealth() == 0) {
                System.out.println("\u001B[34;1m" + r1.getName() + "KO了" + r2.getName() + "\u001B[0m");
                break;
            }
            r2.aa = 1;
            r2.attack(r1);
            if (r1.getHealth() <= 50 && b) {
                System.out.println("\u001B[32;1m" + r1.getName() + "进行了变身\u001B[0m");
                r1 = new role("维什戴尔", 50, 6);
                r1.setssb(3);
                b = false;
            } else if (r1.getHealth() == 0) {
                System.out.println("\u001B[34;1m" + r2.getName() + "KO了" + r1.getName() + "\u001B[0m");
                break;
            }
        }
    }
}
