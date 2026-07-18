public class UppercaseCounter {
    //task15.Bir mətndə böyük və kiçik hərflərin sayını ayrı-ayrılıqda tapın.
    //Character.isUpperCase və Character.isLowerCase metodlarından istifadə edin.
    //Hər iki nəticəni çap edin.
    public static void main(String[] args) {
        String text = "hello this is my COMPUTER";
        int upper = 0, lower = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper++;
            } else if (Character.isLowerCase(ch)) {
                lower++;
            }
        }

        System.out.println("Upper letters: " + upper);
        System.out.println("Lower letters: " + lower);
    }
}