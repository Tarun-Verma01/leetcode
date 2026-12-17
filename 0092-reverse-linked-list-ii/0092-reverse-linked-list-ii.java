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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null) return null;
        int n = right-left+1;
        int [] arr = new int[n];

        ListNode temp = head;
        ListNode start = null;
        ListNode end = null;
        for(int i=1;i<left;i++)
        {
            temp = temp.next;
        }
        start=temp;
        temp=head;

        for(int i=1;i<right;i++)
        {
            temp = temp.next;
        }
        end=temp;
        temp=start;

        for(int i=0;i<n;i++)
        {
            arr[i] = temp.val;
            temp=temp.next;
        }
        temp=start;

        int i=0;
        int j=arr.length-1;
        while(i<j)
        {
            int t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
            i++;
            j--; 
        }

        for(int k=0;k<n;k++)
        {
            temp.val = arr[k];
            temp = temp.next;
        }

        return head;

    }
}