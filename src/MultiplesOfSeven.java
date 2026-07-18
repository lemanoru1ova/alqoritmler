public class MultiplesOfSeven {
    //task4 100 ilə 200 arasında 7-yə bölünən ədədləri ekrana çıxarın və neçə dənə olduğunu sayın.
    //Loop istifadə edin.
    public static void main(String[] args) {
        int count = 0;
        System.out.print("Numbers between 100 and 200 divisible by 7: ");

        for (int i = 100; i <= 200; i++) {
            if (i % 7 == 0) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println("\ncount: " + count);
    }
}