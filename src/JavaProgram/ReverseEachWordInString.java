package JavaProgram;

public class ReverseEachWordInString {
    public static void main(String[] args) {
        String sentence = "India is my Country";
        String[] words =sentence.split(" ");
        String result ="";

        for(String word: words){
            String reversedwrod ="";
            for(int i=word.length()-1; i>=0; i--){
                reversedwrod = reversedwrod + word.charAt(i);
            }
            result = result +reversedwrod+" ";
        }

        result=result.trim();

        System.out.println("Original: " + sentence);
        System.out.println("Reversed each word: " + result);


    }
}
