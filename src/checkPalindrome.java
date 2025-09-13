public class checkPalindrome {

    public static String reverse(String str) {
        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }

        return reversed;
    }

    public static void main(String[] args) {
        String name = "Level";
        String result = reverse(name);

        System.out.println("Original name: " + name);
        System.out.println("Reversed name: " + result);

        if (name.toLowerCase().equals(result.toLowerCase())) {
            System.out.println("'" + name + "' is a palindrome!");
        } else {
            System.out.println("'" + name + "' is not a palindrome.");
        }
    }
}