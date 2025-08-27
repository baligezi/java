
import java.util.Random;

public class role {

    private String name;
    private int health;
    private int a;
    private int ssa;
    private int ssb;

    public role() {
    }

    public role(String name, int health, int a) {
        this.name = name;
        this.health = health;
        this.a = a;
    }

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
    int aa = 0;
    int hl = 0;

    public void attack(role role) {
        Random r = new Random();
        String lskills[] = {"日晷", "狼魂", "慵怠者悲鸣", "逐猎狂飙", "终幕·浩劫"};
        String wskills[] = {"红桃K", "惊吓盒子", "D12", "定点清算", "饱和复仇", "爆裂黎明"};
        String hurtt[] = {"不错", "较差", "拔群"};
        int sl = r.nextInt(2) + ssa;
        int wl = r.nextInt(3) + ssb;
        int hurt = r.nextInt(20) + a;
        if (hurt <= 6) {
            hl = 1;
        } else if (hurt > 6 && hurt <= 14) {
            hl = 0;
        } else {
            hl = 2;
        }
        int blood = role.getHealth() - hurt;
        blood = blood < 0 ? 0 : blood;
        role.setHealth(blood);
        if (aa == 0) {
            System.out.printf("\u001B[34m%s对%s使用了%s效果%s并造成伤害\u001B[31;1m%s\u001B[34m%s剩下血量--\u001B[31;1m%s\u001B[0m", this.getName(), role.getName(), wskills[wl], hurtt[hl], hurt, role.getName(), blood);
            System.out.println(" ");
        } else if (aa == 1) {
            System.out.println("\u001B[34m" + this.getName() + "对" + role.getName() + "使用了" + lskills[sl] + "效果" + hurtt[hl] + " 并造成伤害\u001B[31;1m" + hurt + "\u001B[34m" + role.getName() + "剩下血量--" + "\u001B[31;1m" + blood + "\u001B[0m");
        }
    }
}
