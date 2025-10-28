public class Character {
    private String name;
    private double HP;
    public Character() {
    }
    public Character(String name, double HP) {
        this.name = name;
        this.HP = HP;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getHP() {
        return HP;
    }
    public void setHP(double HP) {
        this.HP = HP;
    }
}