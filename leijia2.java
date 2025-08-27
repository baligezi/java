public class leijia2 {
    public static void main(String[] args) {
        /*需求:在实际开发中,如果要获取一个范围中的每一个数据时,会用到循环   
        求1-100之间的偶数和*/
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0){
                sum += i;
            }
        }System.out.println(sum);
    }
}