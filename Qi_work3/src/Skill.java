import java.util.Random;

public class Skill {
    private String name;
    private double damage;
    private int CRT;
    private boolean CanAttackAgain;

    public Skill(){
        this.name = "";
        this.damage = 0;
        this.CRT = 0;
        this.CanAttackAgain  = false;
    }

    public Skill(String name, double damage, int CRT) {
        this.name = name;
        this.damage = damage;
        this.CRT = CRT;
        this.CanAttackAgain = false;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setCRT(int CRT) {
        this.CRT = CRT;
    }
    public int getCRT() {
        return CRT;
    }
    public void setDamage(double damage) {
        this.damage = damage;
    }
    public double getDamage() {
        Random r = new Random();
        return damage + r.nextInt(2, 10);
    }
    public void setCanAttackAgain(boolean CanAttackAgain) {
        this.CanAttackAgain = CanAttackAgain;
    }
    public boolean getCanAttackAgain() {
        return CanAttackAgain;
    }
}
