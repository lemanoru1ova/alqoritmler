import java.util.Scanner;
//task10.İstifadəçidən Celsius dərəcəsi daxil etməsini istəyin və Fahrenheit-ə çevirin.
//Formul: F = C × 9/5 + 32
//Nəticəni çap edin. Scanner istifadə edin.
public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter celcius: ");
        double c = scanner.nextDouble();
        double f = c * 9.0 / 5 + 32;

        System.out.println(c + "°C = " + f + "°F");
        scanner.close();
    }
}