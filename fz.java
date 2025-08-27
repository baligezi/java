public class fz {
    public static void main(String[] args) {
        //直接调用
        sb(10,20,30);
        //赋值调用
        int e = sb(20,30,40);
        System.out.println(e);
        //输出调用
        System.out.println(sb(40,50,100));
        
    }
    public static int sb(int a, int b, int c) {
        int i = a + b + c;
        return i;
    }
}