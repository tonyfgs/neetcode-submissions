/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        int coef = 1;
        int val1 = 0;
        int val2 = 0;
        while(l1 != null){
            val1 += (l1.val*coef);
            coef*=10;
            l1 = l1.next;
        }

        coef =1;

        while(l2 != null){
            val2 += (l2.val*coef);
            coef*=10;
            l2 = l2.next;
        }

        int sum = val1 + val2;
        ListNode result = new ListNode();
        ListNode head = result;
        while(sum != 0){
            
            int lastNumber = sum%10;
            result.val = lastNumber;
            sum /= 10;
            if(sum != 0){
                result.next = new ListNode();
                result = result.next;
            }
            
        }

        return head;
        
    }
}
