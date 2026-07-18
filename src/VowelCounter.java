public class VowelCounter {
    //task11. Bir mətn dəyişəndə saxlanılır.
    //Mətndəki sait hərflərin (a, e, i, o, u) sayını tapın və çap edin.
    //charAt və loop istifadə edin.
    public static void main(String[] args) {
        String text = "Hello World";
        int count = 0;
        String vowels = "aeiouAEIOU";

        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) {
                count++;
            }
        }

        System.out.println("vowels count: " + count);
    }
}