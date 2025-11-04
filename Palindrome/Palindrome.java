public class Palindrome {
    public static boolean isPalindrome(String s) {
        String s2 = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            s2 += s.charAt(i);
        }

        return s.toLowerCase().equals(s2.toLowerCase());
    }
}