class Solution {
    public static boolean isPalinArray(int[] arr) {
       for(int num : arr){
           if(!isPalindrome(num)){
               return false;
           }
       }
       return true;
    }
    
    public static boolean isPalindrome(int num){
        int original = num;
        long rev = 0;
        
        while(num>0){
            int digit = num%10;
            rev = rev * 10 + digit;
            num = num/10;
        }
        return original == rev;
    }
}