import java.util.Scanner;
//task14.İstifadəçidən daxil edilən mətni loop ilə tərsinə çevirin.
//StringBuilder.reverse istifadə etmək qadağandır.
//Məsələn: &quot;salam&quot; - &quot;malas&quot;
public class StringReverser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the text: ");
        String text = scanner.nextLine();
        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }

        System.out.println("reversed: " + reversed);
        scanner.close();
    }
}