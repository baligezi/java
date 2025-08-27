
public class new6 {

    public static void main(String[] args) {
        /*某系统的数字密码（大于）。比如1983，采用加密方式进行传输，
        规则如下：
        每位数加上5
        再对10求余，
        最后将所有数字反转，
        得到一串新数。*/
        int[] arr = new int[]{1, 9, 8, 3};
        int number = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (arr[i] + 5) % 10;
            number = number * 10 + arr[i];
        }
        StringBuilder code = new StringBuilder();
        for (int i = arr.length - 1; i >= 0; i--) {
            code.append(arr[i]);
        }
        code.reverse();
        System.out.println(code);
    }
}
