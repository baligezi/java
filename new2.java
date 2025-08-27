
public class new2 {

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int arrayy[] = arrf(arr, 3, 7);
        for (int i = 0; i < arrayy.length; i++) {
            System.out.println(arrayy[i]);
        }
    }

    public static int[] arrf(int arr[], int from, int to) {
        int array[] = new int[to - from];
        int sz = 0;
        for (int i = from; i < to; i++) {
            array[sz] = arr[i];
            sz++;
        }
        return array;
    }
}
