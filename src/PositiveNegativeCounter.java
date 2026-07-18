public class PositiveNegativeCounter {
    //task23.Bir int array verilir (müsbət və mənfi ədədlər qarışıq olsun).
    //Müsbət, mənfi və sıfır olan elementlərin sayını ayrı-ayrılıqda tapın.
    //Hər üç nəticəni çap edin.
    public static void main(String[] args) {
        int[] arr = {5, -2, 0, 8, -7, 0, 3, -1, 6};
        int positive = 0, negative = 0, zero = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) positive++;
            else if (arr[i] < 0) negative++;
            else zero++;
        }

        System.out.println("positive: " + positive);
        System.out.println("negative: " + negative);
        System.out.println("zero: " + zero);
    }
}