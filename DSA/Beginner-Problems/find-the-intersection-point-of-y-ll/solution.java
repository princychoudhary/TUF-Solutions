/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
 */

class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode tempA = headA;
        ListNode tempB = headB;

        while(tempA != tempB) {

            if(tempA == null) {
                tempA = headB;
            }
            else {
                tempA = tempA.next;
            }

            if(tempB == null) {
                tempB = headA;
            }
            else {
                tempB = tempB.next;
            }
        }

        return tempA;
    }
}

