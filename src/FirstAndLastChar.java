import java.util.Scanner;
//task12.İstifadəçidən daxil edilən sözün ilk və son hərfinin eyni olub-olmadığını yoxlayın.
//Məsələn: &quot;kitabk&quot; - eynidir, &quot;salam&quot; - eyni deyil
//Scanner istifadə edin.
public class FirstAndLastChar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter a word: ");
        String word = scanner.nextLine();

        if (word.charAt(0) == word.charAt(word.length() - 1)) {
            System.out.println("they are same");
        } else {
            System.out.println("not same");
        }
        scanner.close();
    }
}
