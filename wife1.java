
import java.util.Random;

public class wife1 {

    public static void main(String[] args) {
        String a[] = {"拉普兰德", "W", "维什戴尔", "莫妮卡", "古明地恋"};
        String b[] = {"挂机", "摆烂", "摸鱼", "ccb领域大佬", "阴暗扭曲爬行"};
        wife[] c = new wife[a.length];
        Random r = new Random();
        for (int i = 0; i < a.length; i++) {
            wife w = new wife();
            int ra = r.nextInt(18, 25);
            int rb = r.nextInt(b.length);
            String name = a[i];
            w.setName(name);
            int age = ra;
            w.setAge(age);
            String gender = "女";
            w.setGender(gender);
            String hobby = b[rb];
            w.setHobby(hobby);
            c[i] = w;
        }
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            wife wife = c[i];
            System.out.println("\u001B[34m" + wife.getName() + "," + wife.getAge() + "," + wife.getGender() + ",爱好--" + wife.getHobby() + "\u001B[0m");
            sum = sum + wife.getAge();
        }
        int sa = sum / a.length;
        System.out.println("\u001B[34m" + a.length + "人平均年龄为" + sa + "\u001B[0m");
        for (int i = 0; i < a.length; i++) {
            wife w = c[i];
            if (w.getAge() < sa) {
                System.out.print("\u001B[34m" + w.getName() + "," + "\u001B[0m");
            }
        }
        System.out.println("\u001B[34m" + "的年龄小于平均值" + "\u001B[0m");
    }
}
