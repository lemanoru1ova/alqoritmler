public class ArrayAverage {
    //task17.Bir int array verilir (dəyərləri özünüz təyin edin).
    //Array elementlərinin ədədi ortasını hesablayın.
    //Ortadan böyük olan elementləri ayrıca çap edin.
    public static void main(String[] args) {
        int[] arr = {5, 12, 8, 20, 15, 7, 3, 18};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        double average = (double) sum / arr.length;
        System.out.println("average: " + average);
        System.out.print("more than average: ");

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > average) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}