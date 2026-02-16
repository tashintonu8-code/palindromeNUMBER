public class PalindromeNumber {
public static void main(String[] args) { 
int num = 121;
 if (isPalindrome(num)) {
 System.out.println(num + " is a palindrome.");
 } else {
 System.out.println(num + " is not a palindrome.");
 }
 }
 public static boolean isPalindrome(int number) {
 int original = number; 
 int reversed = 0;
 while (number != 0) {
 int digit = number % 10;
 reversed = reversed * 10 + digit; number /= 10;
 }
 return original == reversed; 
}
 }