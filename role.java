
import java.util.Random;

/**
 * 游戏角色类，封装了角色的基本属性（姓名、生命值、攻击力等）和攻击行为
 */
public class role {

    // 角色姓名
    private String name;
    // 角色生命值
    private int health;
    // 基础攻击力
    private int a;
    // 技能数组lskills的索引偏移量（影响技能选择范围）
    private int ssa;
    // 技能数组wskills的索引偏移量（影响技能选择范围）
    private int ssb;

    /**
     * 无参构造方法
     */
    public role() {
    }

    /**
     * 有参构造方法，初始化角色核心属性
     *
     * @param name 角色姓名
     * @param health 初始生命值
     * @param a 基础攻击力
     */
    public role(String name, int health, int a) {
        this.name = name;
        this.health = health;
        this.a = a;
    }

    // 以下为各属性的setter和getter方法，用于设置和获取角色属性
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getA() {
        return a;
    }

    public void setssa(int ssa) {
        this.ssa = ssa;
    }

    public int getssa() {
        return ssa;
    }

    public void setssb(int ssb) {
        this.ssb = ssb;
    }

    public int getssb() {
        return ssb;
    }

    // 攻击模式标识：0表示使用wskills技能组，1表示使用lskills技能组
    int aa = 0;
    // 伤害效果等级：0-不错，1-较差，2-拔群（对应hurtt数组索引）
    int hl = 0;

    /**
     * 角色攻击方法，实现对目标角色的攻击逻辑
     *
     * @param role 被攻击的目标角色
     */
    public void attack(role role) {
        Random r = new Random();
        // 角色r2（拉普兰德）的技能数组
        String lskills[] = {"日晷", "狼魂", "慵怠者悲鸣", "逐猎狂飙", "终幕·浩劫"};
        // 角色r1（W）的技能数组
        String wskills[] = {"红桃K", "惊吓盒子", "D12", "定点清算", "饱和复仇", "爆裂黎明"};
        // 伤害效果描述数组
        String hurtt[] = {"不错", "较差", "拔群"};

        // 计算技能索引（基于随机数和偏移量ssa，限制在lskills数组范围内）
        int sl = r.nextInt(2) + ssa;
        // 计算技能索引（基于随机数和偏移量ssb，限制在wskills数组范围内）
        int wl = r.nextInt(3) + ssb;
        // 计算本次攻击伤害值（基础攻击力+a随机值0-19）
        int hurt = r.nextInt(20) + a;

        // 根据伤害值判断伤害效果等级
        if (hurt <= 6) {
            hl = 1; // 较差
        } else if (hurt > 6 && hurt <= 14) {
            hl = 0; // 不错
        } else {
            hl = 2; // 拔群
        }

        // 计算目标角色受击后的生命值（最低为0）
        int blood = role.getHealth() - hurt;
        blood = blood < 0 ? 0 : blood;
        role.setHealth(blood);

        // 根据攻击模式（aa）选择技能组，输出攻击信息（含ANSI颜色控制码美化显示）
        if (aa == 0) {
            // 使用wskills技能组（r1攻击时）
            System.out.printf("\u001B[34m%s对%s使用了%s效果%s并造成伤害\u001B[31;1m%s\u001B[34m%s剩下血量--\u001B[31;1m%s\u001B[0m",
                    this.getName(), role.getName(), wskills[wl], hurtt[hl], hurt, role.getName(), blood);
            System.out.println(" ");
        } else if (aa == 1) {
            // 使用lskills技能组（r2攻击时）
            System.out.println("\u001B[34m" + this.getName() + "对" + role.getName() + "使用了" + lskills[sl]
                    + "效果" + hurtt[hl] + " 并造成伤害\u001B[31;1m" + hurt + "\u001B[34m" + role.getName()
                    + "剩下血量--" + "\u001B[31;1m" + blood + "\u001B[0m");
        }
    }
}
