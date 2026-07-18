public class CharReplacer {
    //task16.Bir mətndə bütün &quot;a&quot; hərflərini &quot;@&quot; simvolu ilə əvəz edin.
    //replace metodu istifadə etmədən, loop ilə həll edin.
    //Məsələn: &quot;salam alma&quot; - &quot;s@l@m @lm@&quot;
    public static void main(String[] args) {
        String text = "salam alma";
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 'a') {
                result += '@';
            } else {
                result += ch;
            }
        }

        System.out.println("result: " + result);
    }
}