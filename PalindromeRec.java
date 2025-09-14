public class PalindromeRec {
    static boolean isPalindrome(int num,int org,int reverse){
        if(num==0){
            return org == reverse;
        }
        int rem=num%10;
        reverse = reverse*10 +rem;
        return isPalindrome(num/10, org, reverse);

    }
    //static int rev;
    static int Palindrome(int num){
        return Palindrome(num);
        }
        //Helper Function
        static int Palindrome(int num,int rev){
            if(num==0){
                return rev;
            }
            return Palindrome(num/10,rev*10 + num%10);
        }

    public static void main(String[] args) {
        boolean result = isPalindrome(151,151,0);
        System.out.println(result?"palindrome":"not");
    }
}
