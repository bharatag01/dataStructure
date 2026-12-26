/* take three pointer and prev=null and curr=head, and temp pointer */

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public ListNode reverseList(ListNode A) {

        ListNode prev=null,temp=null;
        ListNode curr=A;

        while(curr!=null)
        {
            temp=curr.next;//null
            curr.next=prev;//4
            prev=curr;//5
            curr=temp;//null
        }

        return prev;
    }
}
