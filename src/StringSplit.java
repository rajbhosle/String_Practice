import java.util.Arrays;
public class StringSplit {
    public static void main(String[] args) {

        String s1 = "hi@hello@howareyou";

        String[] arr = s1.split("@");

        System.out.println(Arrays.toString(arr));
    }
}
