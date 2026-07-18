import java.util.Scanner;
//task5 İstifadəçi mənfi ədəd daxil edənə qədər ədədləri qəbul edin və cəmini hesablayın.
//Mənfi ədəd daxil edildikdə proqram dayansın və cəmi çap etsin.
//while loop və Scanner istifadə edin.
public class SumUntilNegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int num;

        System.out.println("Enter numbers (enter a negative number to stop): ");
        while (true) {
            num = scanner.nextInt();
            if (num < 0) break;
            sum += num;
        }

        System.out.println("Sum: " + sum);
        scanner.close();
    }
}