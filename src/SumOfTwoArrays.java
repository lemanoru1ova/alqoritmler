public class SumOfTwoArrays {
    //task22.Eyni ölçülü iki int array verilir.
    //Uyğun indekslərdəki elementləri toplayıb üçüncü array-ə yazın.
    //Məsələn: [1, 2, 3] + [4, 5, 6] = [5, 7, 9]
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};
        int[] result = new int[arr1.length];

        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i] + arr2[i];
        }

        System.out.print("resulkt: ");
        for (int num : result) System.out.print(num + " ");
    }
}