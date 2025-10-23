public class StringSwap {
    public static void main(String[] args) {
        String a = "java";
        String b = "Program";

        a = a + b;  // a = "javaProgram"
        b = a.substring(0, a.length() - b.length()); // b = "java"
        a = a.substring(b.length()); // a = "Program"

        System.out.println("After swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
