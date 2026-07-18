import java.util.Scanner;
//task21.Bir int array verilir. İstifadəçidən bir ədəd daxil etməsini istəyin.
//Bu ədədin array-də neçə dəfə təkrarlandığını tapın.
//Məsələn: [3, 5, 3, 7, 3] array-ində 3 ədədi 3 dəfə var.
public class CountOccurrences {
    public static void main(String[] args) {
        int[] arr = {3, 5, 3, 7, 3};
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number you are looking for.: ");
        int target = scanner.nextInt();
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }
        }

        System.out.println(target +"is repeated "+ count + " times");
        scanner.close();
    }
}