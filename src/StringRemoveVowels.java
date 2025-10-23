public class StringRemoveVowels {
        public static void main(String[] args) {
            String str = "Hello, I love my india";
            String result = "";

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                if ("AEIOUaeiou".indexOf(ch) == -1) { // if not a vowel
                    result += ch;
                }
            }
            System.out.println("Original String: " + str);
            System.out.println("String without vowels: " + result);
        }
    }
