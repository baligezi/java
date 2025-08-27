public class sz1 {
    public static void main (String [] args){
        int [] a = {10,20,30};
        String [] b = {"\u001B[31;1m特莉波卡","维什戴尔","\u001B[34;1m宵崎奏\u001B[0m"};
        double [] c = new double [] {3.14,114.514,11.22};
        String d = b[0];
        for (int i = 0;;) {
            System.out.println(b[i++]);
            if (i == b.length) {
                break;
            }
        }
    }   
}
