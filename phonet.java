public class phonet {
    public static void main(String[] args) {
        //创建手机对象
        phone p = new phone();
        //给手机赋值
        p.a = "我喜欢你";
        p.b = 114514;
        System.out.println(p.a);
        System.out.println(p.b);
        p.kw();
        p.play();
    }
}