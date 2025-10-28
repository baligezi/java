public class Manager {
    public static void main(String[] args) {
        Character lapland =  new Character("拉普兰德", 150);
        Character W =  new Character("维什戴尔", 150);
        String[] wskillname = {"红桃K", "惊吓盒子", "D12", "定点清算", "饱和复仇", "爆裂黎明"};
        int[] wadddamage = {0, 2, 10, 5, 5, 14};
        int[] wCRT = {0, 5, -2, 8, 0, -10};
        Skill wSkill = new Skill(wskillname, wadddamage, wCRT);
        String[] lskillname = {"日晷", "狼魂", "慵怠者悲鸣", "逐猎狂飙", "终幕·浩劫"};
        int[] ladddamage = {3, 12, 4, 6, 10};
        int[] lCRT = {0, 30, -5, 10, -5};
        Skill lSkill = new Skill(lskillname, ladddamage, ladddamage);
        wSkill.part = 0;
        lSkill.part = 1;

        while(true){
            wSkill.damage(lapland);
            if(lapland.getHP() <= 0 && W.getHP() <= 0){
                System.out.println("\u001B[33;1m双方平局\u001B[0m");
                break;
            } else if (W.getHP() <= 0) {
                System.out.println("\u001B[33;1m" +  W.getName() + "被" + lapland.getName() + "拿下了\u001B[0m");
                break;
            }
            lSkill.damage(W);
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
