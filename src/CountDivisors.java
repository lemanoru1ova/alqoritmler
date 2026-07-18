import java.util.Scanner;
//İstifadəçidən daxil edilən ədədin bütün bölənlərini ekrana çıxarın və sayını hesablayın.
//Məsələn: 12 - bölənlər: 1, 2, 3, 4, 6, 12, sayı: 6

public class CountDivisors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the number: ");
        int num = scanner.nextInt();
        int count = 0;

        System.out.print("dividers: ");
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println("\ncount: " + count);
        scanner.close();
    }
}
