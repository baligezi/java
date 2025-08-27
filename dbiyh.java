
import java.util.Random;
import java.util.Scanner;

public class dbiyh {
    public static void main(String[] args) {
        Random r = new Random();
        int red[] = new int[33];
        int blue[] = new int[16];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < red.length; i++) {
            red[i] = 1 + i;
        }
        for (int i = 0; i < blue.length; i++) {
            blue[i] = 1 + i;
        }
        System.out.print("\u001B[32;1m请分别输入6个红色球,数字应为1-33且不重复 :\u001B[0m");
        int sa = sc.nextInt();
        int sb = sc.nextInt();
        int sd = sc.nextInt();
        int se = sc.nextInt();
        int sf = sc.nextInt();
        int sg = sc.nextInt();
        int redb[] = {sa, sb, sd, se, sf, sg};
        boolean a = cf(redb);
        if (a == false) {
            System.out.println("\u001B[31;1mbyd乱搞是吧\u001B[0m");
            System.exit(0);
        }
        System.out.println("\u001B[32;1m请再输入1个蓝色球,数字应为1-16 :\u001B[0m");
        int blueb = sc.nextInt();
        if (blueb <= 0 || blueb > 16) {
            System.out.println("\u001B[31;1mbyd乱搞是吧\u001B[0m");
            System.exit(0);
        }    
        int rb = r.nextInt(blue.length) + 1;
        System.out.print("\u001B[35;1m蓝球中奖号码为:" + rb +"\u001B[0m");
        System.out.println(" ");
        int b[] = sjs(r);
        int j = 0;
        int count = 0;
        int countt = 0;
        for (int i = 0; i < b.length; i++) {
            if (redb[j] == b[i]) {
                count++;
            }else if(i == b.length - 1 && j != 5) {
                i = 0;
                j++;
            }
        }
        if (blueb == rb) {
            countt++;
        }
        if ((count == 0 && countt == 0) || count == 0) {
            System.out.println("\u001B[34;1m恭喜你中了0块你个maybe\u001B[0m");
        }
        if ((count == 1 && countt == 1) || countt == 1) {
            System.out.println("\u001B[34;1m恭喜你中了5块\u001B[0m");
        }
        if ((count == 3 && countt == 1) || (count == 4 && countt == 0)) {
            System.out.println("\u001B[34;1m恭喜你中了10块\u001B[0m");
        }
        if ((count == 4 && countt == 1) || (count == 5 && countt == 0)) {
            System.out.println("\u001B[34;1m恭喜你中了200块\u001B[0m");
        }
        if (count == 5 && countt == 1) {
            System.out.println("\u001B[34;1m恭喜你中了3000块\u001B[0m");
        }
        if (count == 6 && countt == 0) {
            System.out.println("\u001B[34;1m恭喜你中了114514块\u001B[0m");
        }
        if (count == 6 && countt == 1) {
            System.out.println("\u001B[34;1m恭喜你中了一个丰川集团捏\u001B[0m");
        }
    }
    public static boolean cf(int redb[]) {
        // 1. 检查所有数字是否在范围内
        for (int num : redb) {
            if (num < 1 || num > 33) {
                return false;
            }
        }
        
        // 2. 双重循环检查重复
        for (int i = 0; i < redb.length; i++) {
            for (int j = i + 1; j < redb.length; j++) {
                if (redb[i] == redb[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int[] sjs(Random r) {
        int[] a = new int[6];  // 创建存储6个红球的数组
        System.out.print("\u001B[35;1m红球中奖号码为:");
    
        // 遍历填充数组的每个位置
        for (int i = 0; i < a.length; i++) {
            int randomNumber;
            boolean isDuplicate;
            
            // 通过do-while确保生成不重复数字
            do {
                randomNumber = r.nextInt(33) + 1;  // 生成1-33随机数
                isDuplicate = false;
                
                // 检查已生成的数字是否重复
                for (int j = 0; j < i; j++) {
                    if (a[j] == randomNumber) {
                        isDuplicate = true;
                        break;  // 发现重复立即跳出循环
                    }
                }
            } while (isDuplicate);  // 重复则重新生成
    
            a[i] = randomNumber;  // 存入数组
            System.out.print(a[i] + " ");  // 实时输出
        }
        
        System.out.println("\u001B[0m");
        return a;
    }
}