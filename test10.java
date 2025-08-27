public class test10 {
    public static void main(String[] args) {
        int a [] = {10,20,30,40,50};
        int c = a.length - 1;
        for (int i = 0; i < a.length; i++) {
            if (i < a.length / 2) 
            {   int j = a[c];
                int b = a[i];
                a [i] = j;
                a [c] = b;
                c--;
            }        
            System.out.print(a[i] + " ");
        }
    }
}
