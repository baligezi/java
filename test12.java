public class test12 {
    public static void main(String[] args){
        double area1 = sb(1.5,3.4);
        double area2 = sb(4.9,0.4);
        if (area1 > area2) {
            System.out.println("\u001B[34;1m第一个长方形更大\u001B[0m");
        }else if (area1 < area2) {
            System.out.println("\u001B[34;1m第二个长方形更大\u001B[0m");
        }else{
            System.out.println("\u001B[34;1m两个长方形一样大\u001B[0m");
        }
    }
    public static double sb(double a,double b) {
        double c = a * b;
        return c;
    }
}