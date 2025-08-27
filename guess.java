import java.util.Random;
import java.util.Scanner;
    public class guess {
        public static void main(String[] args) {
            Random r = new Random();
            Scanner sc = new Scanner(System.in);
            int x = -1;
            int y =100;
            int a = r.nextInt(x,y);
            System.out.println("\u001B[34;1m欢迎来到猜数字游戏");
            System.out.println("请录入0~100中你想猜的数字,注:你有8次的机会\u001B[0m");
            int b = sc.nextInt();
            ++x;
            int c = 0;
            while(true){
                if (b > 100 || b < 0) {
                    System.out.println("\u001B[31;1m数字不符合规定捏\u001B[0m");
                    break;
                }else if (c == 7){
                    System.out.println("\u001B[32;1m级八答不,答案是"+ a +"捏,下次加油\u001B[0m");
                    break;
                }else if (b < x || b > y){
                    System.out.println("\u001B[34;1m超出已知范围了喵\u001B[0m");
                    System.out.println("\u001B[34;1m请再输入一次\u001B[0m");
                    b = sc.nextInt();
                }else if (b > a){
                    y = b;
                    c++;
                    System.out.println("\u001B[31;1m已使用" + c + "次机会\u001B[0m");
                    System.out.println("\u001B[35;1m" + x + "~" + y + "之间" + "\u001B[0m");
                    System.out.println("\u001B[34;1m请再输入一次\u001B[0m");
                    b = sc.nextInt();
                }else if (b < a){
                    x = b;
                    c++;
                    System.out.println("\u001B[31;1m已使用" + c + "次机会\u001B[0m");
                    System.out.println("\u001B[35;1m" + x + "~" + y + "之间" + "\u001B[0m");
                    System.out.println("\u001B[34;1m请再输入一次\u001B[0m");
                    b = sc.nextInt();
                }else if (b == x || b == y){
                    System.out.println("\u001B[34;1m这个数输入过了捏\u001B[0m");
                    System.out.println("\u001B[34;1m请再输入一次\u001B[0m");
                    b = sc.nextInt();
                }else if (a == b){
                    System.out.println("\u001B[32;1m和我想的一样,答案就是" + a + "捏\u001B[0m");
                    break;
                }
            }
        }
    }