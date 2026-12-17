/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head == null) return head;

        ListNode slow = head;
        ListNode fast = head;

        boolean isloop = false;
        while(fast!=null && fast.next!=null)
        {
            slow = slow.next;
            fast = fast.next.next;

            if(fast == slow)
            {
                isloop = true;
                break;
            }
        }

        if(isloop==false)
        {
            return null;
        }
        else
        {
            slow=head;
            while(slow!=fast)
            {
                slow = slow.next;
                fast = fast.next;
            }
            return slow;
        }
    }
}