import java.awt.*;

public class variable4 {
    public static void main(String[] args){
        String blinkText = "\u001B[31;5m警告！\u001B[0m"; // 5表示闪烁
        System.out.println("闪烁文字：" + blinkText);

    }
}