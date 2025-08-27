
import java.util.ArrayList;

/*需求:
1，main方法中定义一个集合，存入三个用户对象。
用户属性为id，username，password
2，要求：定义一个方法，根据id查找对应的用户信息。
如果存在，返回true
如果不存在，返回false*/
public class test36 {

    public static void main(String[] args) {
        ArrayList<test361> list = new ArrayList<>();
        test361 u1 = new test361("\u001B[31m维什戴尔\u001B[0m", "wcnm", "123456");
        test361 u2 = new test361("\u001B[35m拉普兰德\u001B[0m", "nmsl", "123456awa");
        test361 u3 = new test361("\u001B[34m古明地恋\u001B[0m", "otto", "123456qwq");
        list.add(u1);
        list.add(u2);
        list.add(u3);
        int flag = sb(list, "otto");
        if (flag != -1) {
            test361 love = list.get(flag);
            System.out.println(love.getUsername());
        }
    }

    public static int sb(ArrayList<test361> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            //list.get(i).getId().equals(id);
            test361 u = list.get(i);
            String uid = u.getId();
            if (uid.equals(id)) {
                //如果找到了直接返回true
                return i;
            }
        }
        return -1;
    }
}
