class Solution {
    public int countOddDigit(int n) {


if(n == 0){
    return 0;
}
int cnt = 0;
while(n>0){
     int digit = n%10;
     if(digit%2 != 0){
        cnt = cnt+1;
     }
     n = n/10;
}
 return cnt;
    }
}