
public class new9 {

    public static void main(String[] args) {
        new9n[] arr = new new9n[3];
        new9n S1 = new new9n("001", "W", 1145, 200);
        new9n S2 = new new9n("002", "维什戴尔", 1145, 200);
        new9n S3 = new new9n("003", "巴黎鸽子", 1145, 200);

        arr[0] = S1;
        arr[1] = S2;
        arr[2] = S3;

        for (int i = 0; i < arr.length; i++) {
            new9n sb = arr[i];
            System.out.println("\u001B[31;1m" + sb.getId() + ", " + sb.getName() + ", " + sb.getPrice() + ", " + sb.getCount() + "\u001B[0m");
        }
    }
}
