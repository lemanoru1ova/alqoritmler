public class SwapVariables {
    //task8. İki dəyişəndə saxlanılan ədədləri üçüncü dəyişən istifadə etmədən yerlərini dəyişin.
    //Dəyişmədən əvvəl və sonra qiymətləri çap edin.
    public static void main(String[] args) {
        int a = 10, b = 20;
        System.out.println("before: a = " + a + ", b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("after: a = " + a + ", b = " + b);
    }
}