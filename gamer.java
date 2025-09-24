
/**
 * 游戏主类，负责初始化角色并控制战斗流程
 */
public class gamer {

    public static void main(String[] args) {
        // 初始化角色1：名称"W"，初始生命值100，基础攻击力1
        role r1 = new role("W", 100, 1);
        // 初始化角色2：名称"拉普兰德"，初始生命值120，基础攻击力1
        role r2 = new role("拉普兰德", 120, 1);

        // 变身标记：a控制r2是否可变身，b控制r1是否可变身（确保只变身一次）
        boolean a = true;
        boolean b = true;

        // 战斗循环：双方轮流攻击，直到一方生命值为0
        while (true) {
            // r1对r2发动攻击
            r1.attack(r2);
            // 设置r1的攻击模式为0（使用wskills技能组）
            r1.aa = 0;

            // 检查r2是否满足变身条件（生命值≤60且未变身过）
            if (r2.getHealth() <= 60 && a) {
                System.out.println("\u001B[32;1m" + r2.getName() + "进行了变身\u001B[0m");
                // 变身：创建新角色"荒芜拉普兰德"，更新生命值、攻击力和技能偏移量
                r2 = new role("荒芜拉普兰德", 60, 3);
                r2.setssa(2); // 调整技能索引偏移量
                a = false; // 标记为已变身，避免重复变身
            } // 若r2生命值为0，判定r1胜利，结束战斗
            else if (r2.getHealth() == 0) {
                System.out.println("\u001B[34;1m" + r1.getName() + "KO了" + r2.getName() + "\u001B[0m");
                break;
            }

            // 设置r2的攻击模式为1（使用lskills技能组）
            r2.aa = 1;
            // r2对r1发动攻击
            r2.attack(r1);

            // 检查r1是否满足变身条件（生命值≤50且未变身过）
            if (r1.getHealth() <= 50 && b) {
                System.out.println("\u001B[32;1m" + r1.getName() + "进行了变身\u001B[0m");
                // 变身：创建新角色"维什戴尔"，更新生命值、攻击力和技能偏移量
                r1 = new role("维什戴尔", 50, 6);
                r1.setssb(3); // 调整技能索引偏移量
                b = false; // 标记为已变身，避免重复变身
            } // 若r1生命值为0，判定r2胜利，结束战斗
            else if (r1.getHealth() == 0) {
                System.out.println("\u001B[34;1m" + r2.getName() + "KO了" + r1.getName() + "\u001B[0m");
                break;
            }
        }
    }
}
