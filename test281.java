
import java.util.Scanner;

public class test281 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String talk = sc.next();
        String[] arr = {"fuck", "shit", "你妈"};
        for (int i = 0; i < arr.length; i++) {
            talk = talk.replace(arr[i], "***");
        }
        System.out.println(talk);
    }
}
