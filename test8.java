public class test8 {
    public static void main(String[] args){
        int [] a = {33,5,66,44,55};
        int b = a[0];
        int c = a[0];
        for(int i = 1;i < a.length;i++) {
            if (b < a[i]) {
                b = a[i];
            }else if(c > a[i]){
                c = a[i];
            }
        }
        System.out.println(b);
        System.out.println(c);
    }
}
