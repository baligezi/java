
import java.util.ArrayList;

public class test37 {

    public static void main(String[] args) {
        ArrayList<phtwo> list = new ArrayList<>();
        phtwo p1 = new phtwo("小米", 11445, "white");
        phtwo p2 = new phtwo("红米", 2000, "red");
        phtwo p3 = new phtwo("紫米", 1145, "purple");
        list.add(p1);
        list.add(p2);
        list.add(p3);
        ArrayList<phtwo> phone = getphoneinfo(list);
        for (int i = 0; i < phone.size(); i++) {
            phtwo pho = phone.get(i);
            System.out.println(pho.getName() + ", " + pho.getMoney() + ", " + pho.getColor());
        }
    }

    //如果我们要返回多个数据，可以把这些数据先放到一个容器当中，再把容器返回
    //集合 数组
    public static ArrayList<phtwo> getphoneinfo(ArrayList<phtwo> list) {
        ArrayList<phtwo> fk = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            phtwo p = list.get(i);
            int price = p.getMoney();
            if (price < 3000) { //若手机价格低于3000就返回fk
                fk.add(p);
            }
        }
        return fk;
    }
}
