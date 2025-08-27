
public class car {

    private String name;
    private int money;
    private String color;

    public car() {
    }

    public car(String name, int money, String color) {
        this.name = name;
        this.money = money;
        this.color = color;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getMoney() {
        return money;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }
}
