import java.util.Scanner;
//task3 İstifadəçidən daxil edilən ədədin sadə ədəd olub-olmadığını yoxlayın.
//Scanner istifadə edin.
public class PrimeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter a number: ");
        int num = scanner.nextInt();
        boolean isPrime = true;

        if (num < 2) {
            isPrime = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        System.out.println(num + (isPrime ? " is a prime number" : " is not a prime number"));
        scanner.close();
    }
}