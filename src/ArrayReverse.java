public class ArrayReverse {
    //task20.Bir int array verilir (dəyərləri özünüz təyin edin).
    //Array elementlərini əks sıra ilə yeni bir array-ə köçürün.
    //Hər iki array-i çap edin.
    public static void main(String[] args) {
        int[] original = {1, 2, 3, 4, 5};
        int[] reversed = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            reversed[i] = original[original.length - 1 - i];
        }

        System.out.print("Original: ");
        for (int num : original) System.out.print(num + " ");
        System.out.print("\nreversed: ");
        for (int num : reversed) System.out.print(num + " ");
    }
}