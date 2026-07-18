import java.util.Scanner;
//task9. İstifadəçidən daxil edilən ədədin neçə rəqəmli olduğunu loop ilə tapın.
//String-ə çevirmək qadağandır, / operatorundan istifadə edin.
//Məsələn: 45690 - 5 rəqəmli
public class DigitCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter a number: ");
        int num = scanner.nextInt();
        int count = 0;
        int temp = num;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                temp /= 10;
                count++;
            }
        }

        System.out.println(num + " - " + count + " digits");
        scanner.close();
    }
}