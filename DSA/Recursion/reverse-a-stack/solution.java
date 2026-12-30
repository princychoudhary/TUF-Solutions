import java.util.*;
 
class Solution {
    // Helper method to insert element at bottom
    private void insertAtBottom(Stack<Integer> st, int x) {
        if (st.isEmpty()) {
            st.push(x);
            return;
        }
        int top = st.pop();
        insertAtBottom(st, x);
        st.push(top);
    }
 
    // Recursive stack reversal
    public void reverseStack(Stack<Integer> st) {
        if (st.isEmpty()) return;
 
        int top = st.pop();
        reverseStack(st);
        insertAtBottom(st, top);
    }
}
 
// ---------------- Separate Main Class ----------------
class MainClass {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
 
        Solution sol = new Solution();
        sol.reverseStack(st);
 
        while (!st.isEmpty()) {
            System.out.print(st.pop() + " ");
        }
        // Output: 1 2 3 4
    }
}