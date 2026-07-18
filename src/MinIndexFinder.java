public class MinIndexFinder {
    //task25.Bir int array verilir (dəyərləri özünüz təyin edin).
    //Ən kiçik elementin özünü yox, hansı indeksdə yerləşdiyini tapın.
    //Əgər ən kiçik element bir neçə dəfə təkrarlanırsa, ilk indeksi çap edin.
    public static void main(String[] args) {
        int[] arr = {12, 5, 8, 5, 3, 9, 3};
        int min = arr[0];
        int index = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
                index = i;
            }
        }

        System.out.println("Smallest element is in " + index);
    }
}