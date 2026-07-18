import java.util.Scanner;
//task7. İstifadəçidən əsas (a) və qüvvət (n) daxil etməsini istəyin.
//Math.pow istifadə etmədən, loop ilə a^n qiymətini hesablayın.
//Məsələn: a=3, n=4 - 81
public class PowerWithLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("number (a): ");
        int a = scanner.nextInt();
        System.out.print("power (n): ");
        int n = scanner.nextInt();

        int result = 1;
        for (int i = 0; i < n; i++) {
            result *= a;
        }

        System.out.println(a + "^" + n + " = " + result);
        scanner.close();
    }
}