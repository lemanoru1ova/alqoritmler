import java.util.Scanner;
//task24.İstifadəçidən il daxil etməsini istəyin və uzun il (leap year) olub-olmadığını yoxlayın.
//Qayda: il 4-ə bölünürsə uzun ildir, amma 100-ə bölünüb 400-ə bölünmürsə uzun il deyil.
public class LeapYearCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the year: ");
        int year = scanner.nextInt();

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        System.out.println(year + " " + (isLeap ? "is the longets year" : "is not the longest year"));
        scanner.close();
    }
}