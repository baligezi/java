
import java.util.Random;

public class new5 {

    public static void main(String[] args) {
        //在唱歌比赛中，有6名评委给选手打分，分数范围是[0-100]之间的整数。
        //选手的最后得分为：去掉最高分、最低分后的4个评委的平均分，请完成上述过程并计算出选手的得分。
        int save[] = pf();
        //分析：

        //4.求出数组中6个分数的总和
        int max = max(save);
        int min = min(save);
        int sum = 0;
        for (int i = 0; i < save.length; i++) {
            sum = sum + save[i];
        }
        //求平均值
        //5.(总和-最大值-最小值) / 4
        int count = (sum - max - min) / (save.length - 2);
        System.out.println("\u001B[31;1m最终得分为:" + count + "\u001B[0m");
    }

    //最大值
    //2.求出数组中的最大值
    public static int max(int save[]) {
        int max = save[0];
        for (int i = 0; i < save.length; i++) {
            if (max < save[i]) {
                max = save[i];
            }
        }
        System.out.println("\u001B[32;1m最大值为:" + max + "\u001B[0m");
        return max;
    }

    //最小值
    //3.求出数组中的最小值
    public static int min(int save[]) {
        int min = save[0];
        for (int i = 0; i < save.length; i++) {
            if (min > save[i]) {
                min = save[i];
            }
        }
        System.out.println("\u001B[32;1m最小值为:" + min + "\u001B[0m");
        return min;
    }

    //评分
    //1.定义一个数组，用来存储6名评委的打分（0~100）
    public static int[] pf() {
        Random r = new Random();
        int saves[] = new int[6];
        System.out.println("\u001B[34;1m各位老师打出的评分是:");
        for (int i = 0; i < 6; i++) {
            if (i < 5) {
                int df = r.nextInt(0, 101);
                saves[i] = df;
                System.out.print(df + " ");
            } else {
                int df = r.nextInt(0, 101);
                saves[i] = df;
                System.out.println(df + "\u001B[0m");
            }
        }
        return saves;
    }
}
