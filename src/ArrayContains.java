import java.util.Scanner;
//task.19Bir int array verilir. İstifadəçidən bir ədəd daxil etməsini istəyin.
//Bu ədədin array-də olub-olmadığını yoxlayın.
//Varsa hansı indeksdə olduğunu, yoxdursa &quot;tapılmadı&quot; mesajını çap edin.
public class ArrayContains {
    public static void main(String[] args) {
        int[] arr = {15, 23, 42, 7, 31, 56, 18};
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the number you search: ");
        int target = scanner.nextInt();
        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Number finded in " + index );
        } else {
            System.out.println("error");
        }
        scanner.close();
    }
}