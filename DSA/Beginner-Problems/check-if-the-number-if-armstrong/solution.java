class Solution {
    public boolean isArmstrong(int n) {

        int original = n;
        int sum = 0;

        int digits = String.valueOf(n).length();

        while (n > 0) {

            int rem = n % 10;

            sum += (int) Math.pow(rem, digits);

            n = n / 10;
        }

        return sum == original;
    }
}