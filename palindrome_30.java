public class palindrome_30 {
    static void isPalindrome(String str){
        boolean iPalindrome = true;
        int l = 0, r = str.length() - 1;
        while(l < r){
            if(str.charAt(l) != str.charAt(r)){
                iPalindrome = false;
                break;
            }
            l++;
            r--;

        }
        if(iPalindrome) System.out.println(str + " is a palindrome");
        else System.out.println(str+ " is not a palindrome");
    }
    static void main(String[] args) {
        String n = "apple";
        String s = "racecar";
        isPalindrome(n);
        isPalindrome(s);
    }
}
