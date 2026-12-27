class Solution {
    public void pattern6(int n) {
   for (int i = 0; i < n; i++) {
            
            // Inner loop which loops for the columns.
            for (int j = 0; j < n-i; j++) {
                System.out.print(j+1);
            }
            /* As soon as stars for each iteration are printed,
             move to the next row and give a line break */
            System.out.println();
        }
    }
 
    public static void main(String[] args) {
        int N = 5;
 
        // Create an instance of Solution class
        Solution sol = new Solution();
 
        sol.pattern6(N);
    }
}