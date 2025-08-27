public class math7 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 101; i < 201; i++) {
            boolean sb = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    sb = false;
                    break;
                }
            }
            if (sb == true) {
                count++;
                System.out.println("\u001B[36;1m当前质数为" + i + "\u001B[0m");
            }
        }
        System.out.println("\u001B[36;1m100-200中共有" + count + "个素数\u001B[0m");
    }
}