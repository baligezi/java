public class Manager {
    public static void main(String[] args) {
        Character lapland =  new Character("拉普兰德", 150);
        Character W =  new Character("维什戴尔", 150);
        Skill wSkill = new Skill();
        Skill lSkill = new Skill();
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
