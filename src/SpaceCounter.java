public class SpaceCounter {
    //task13. Bir cümlə dəyişəndə saxlanılır.
    //Cümlədəki boşluqların sayını tapın və bunun əsasında sözlərin sayını hesablayın.
    //Məsələn: &quot;java muellimimiz cox yaxsidir&quot; -3 boşluq, 4 söz
    public static void main(String[] args) {
        String sentence = "java muellimimiz cox yaxsidir";
        int spaceCount = 0;

        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int wordCount = spaceCount + 1;
        System.out.println(spaceCount + " bosluq, " + wordCount + " soz");
    }
}