class Solution {
    public boolean isPalindrome(int n) { 

    if(n<0){
        return false;
    } 

    int rev =  reverse(n);
    if(n == rev){
        return true;
    }
    else return false;
    }
    

    
      
      private int reverse(int n){
         int rev = 0;
         while(n>0){
        int digit = n%10;
         rev = rev*10 + digit;
        n = n/10;
      }
      return rev;
      }
    }    
