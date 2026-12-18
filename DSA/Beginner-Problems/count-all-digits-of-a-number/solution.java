class Solution {
    public int countDigit(int n) {
 if (n == 0) return 1;
 
        // Set counter to 0
        int cnt = 0;
 
        // Iterate until n is greater than zero
        while (n > 0) {
            // Increment count of digits
            cnt = cnt + 1;
            n = n / 10;
        }
 
        return cnt;
    }
}