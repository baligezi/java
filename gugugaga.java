public class gugugaga {
    public static void main(String [] args){
        for (int i = 1; i < 6; i++) {
            //由于高松灯捡石头时第三个长得很正常所以扔掉没捡
            if(i == 4){
                break;
            }
            System.out.println("\u001B[34;1m这是高松灯拾的第\u001B[0m" + i + "\u001B[34;1m个石头\u001B[0m");
        }
    }
}
