import java.util.Scanner;
//task1.İstifadəçidən daxil edilən ədədin rəqəmlərinin cəmini tapın.
//% və / operatorlarından istifadə edin.
//Məsələn: 4728 - 4+7+2+8 = 21

public class DigitSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter number: ");
        int num = scanner.nextInt();
        int sum = 0;
        int temp = num;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        System.out.println("Sum of the digits: " + sum);
        scanner.close();
    }
}