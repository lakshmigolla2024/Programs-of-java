package Javaprograms;

public class Reversestring {

	public static void main(String[] args) {
		String s = "hello world program";
        String[] words = s.split(" ");
        String result = "";

        for (String word : words) {
            String reversed = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reversed += word.charAt(i);
            }
            result += reversed + " ";
        }

        System.out.println(result.trim());
    }
}
	


