import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Character {
    private String name;
    private double HP;
    private List<Skill> skills;
    public Character(){
        this.name = "";
        this.HP = 150;
        this.skills = new ArrayList<>();
    }

    public Character(String name, double HP) {
        this.name = name;
        this.HP = HP;
        this.skills = new ArrayList<>();
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getHP() {
        if (HP <= 0) {
            HP = 0;
        }
        return HP;
    }
    public void setHP(double HP) {
        this.HP = HP;
    }

    public void AddSkill(Skill skill){
        skills.add(skill);
    }

    public void Attack (Character target){
        Random r = new Random();
        int effect;
        String[] damages = {"一般", "不错", "极佳"};
        int RSkill = r.nextInt(0, skills.toArray().length);
        int CRT = r.nextInt(0, 101);
        double Damage = this.skills.get(RSkill).getDamage();
        if (CRT <= this.skills.get(RSkill).getCRT()) {
            String CRTT = "\u001B[35m(漂亮的暴击)";//显示是否暴击
            Damage = Damage * 2;
            if (Damage <= 10) {
                effect = 0;//一般
            } else if (Damage > 10 && Damage <= 18) {
                effect = 1;//不错
            } else {
                effect = 2;//极佳
            }

            int again = 0;
            while (this.skills.get(RSkill).getCanAttackAgain() && again < 2) {
                RSkill = r.nextInt(0, skills.toArray().length);
                System.out.println("\u001B[34;1m重投!(当前伤害为" + Damage + ")\u001B[0m");
                Damage = this.skills.get(RSkill).getDamage() + Damage;
                again++;
            }



            target.setHP(target.getHP() - Damage);
            System.out.printf("\u001B[32;1m%s对%s使用了【\u001B[34m%s\u001B[32m】,造成\u001B[31m%s\u001B[32m点伤害,效果%s,%s剩下\u001B[31m%s%s\u001B[0m\n",
                    this.name, target.getName(),this.skills.get(RSkill).getName(), Damage, damages[effect] , target.getName(), target.getHP(), CRTT);
        }else {
            if (Damage <= 10) {
                effect = 0;//一般
            } else if (Damage > 10 && Damage <= 18) {
                effect = 1;//不错
            } else {
                effect = 2;//极佳
            }

            int again = 0;
            while (this.skills.get(RSkill).getCanAttackAgain() && again < 2) {
                    RSkill = r.nextInt(0, skills.toArray().length);
                    System.out.println("\u001B[34;1m重投!(当前伤害为" + Damage + ")\u001B[0m");
                    Damage = this.skills.get(RSkill).getDamage() + Damage;
                    again++;
            }


            target.setHP(target.getHP() - Damage);
            System.out.printf("\u001B[32;1m%s对%s使用了【\u001B[34m%s\u001B[32m】,造成\u001B[31m%s\u001B[32m点伤害,效果%s,%s剩下\u001B[31m%s\u001B[0m\n",
                    this.name, target.getName(), this.skills.get(RSkill).getName(), Damage, damages[effect] , target.getName() ,target.getHP());
        }
    }
}
