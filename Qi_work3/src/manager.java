public class manager {
    public static void main(String[] args) {
        Character W = new Character("维什戴尔", 150);
        Character lapland = new Character("拉普兰德", 150);
        Skill w1 = new Skill("红桃K", 0, 30);
        Skill w2 = new Skill("惊吓盒子",  2, 25);
        Skill w3 = new Skill("D12", 10, 32);
        Skill w4 = new Skill("定点清算", 5, 22);
        Skill w5 = new Skill("饱和复仇", 5, 30);
        Skill w6 = new Skill("爆裂黎明", 14, 20);

        Skill l1 = new Skill("日晷", 3, 25);
        Skill l2 = new Skill("狼魂", 12, 5);
        Skill l3 = new Skill("慵怠者悲鸣", 4, 30);
        Skill l4 = new Skill("逐猎狂飙", 6, 15);
        Skill l5 = new Skill("终幕·浩劫", 10, 28);
        l5.setCanAttackAgain(true);

        W.AddSkill(w1);
        W.AddSkill(w2);
        W.AddSkill(w3);
        W.AddSkill(w4);
        W.AddSkill(w5);
        W.AddSkill(w6);

        lapland.AddSkill(l1);
        lapland.AddSkill(l2);
        lapland.AddSkill(l3);
        lapland.AddSkill(l4);
        lapland.AddSkill(l5);

        while (true){
            W.Attack(lapland);
            if(lapland.getHP() <= 0 && W.getHP() <= 0){
                System.out.println("\u001B[33;1m双方平局\u001B[0m");
                break;
            } else if (W.getHP() <= 0) {
                System.out.println("\u001B[33;1m" +  W.getName() + "被" + lapland.getName() + "拿下了\u001B[0m");
                break;
            }
            lapland.Attack(W);
            if (W.getHP() <= 0 && lapland.getHP() <= 0) {
                System.out.println("\u001B[33;1m双方平局\u001B[0m");
                break;
            } else if(lapland.getHP() <= 0){
                System.out.println("\u001B[33;1m" +  lapland.getName() + "被" + W.getName() + "拿下了\u001B[0m");
                break;
            }
        }
    }
}
