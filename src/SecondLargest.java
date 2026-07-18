public class SecondLargest {
    //task18.Bir int array verilir (dəyərləri özünüz təyin edin).
    //Array-dəki ikinci ən böyük ədədi tapın.
    //Sort istifadə etmək qadağandır, loop ilə həll edin.
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 34, 67, 23};
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }

        System.out.println("second max: " + secondMax);
    }
}