/** find the middle and then create new list by  ListNode head2=slow.next, slow.next=null.
reverse the second list and compare each element one by one.
forget to move pointer in list inside while loop so we get time limit exceeded because while loop will run continuoulsy
*/

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public int lPalin(ListNode A) {

        ListNode slow=A;
        ListNode fast=A;
        
        while(fast.next!=null && fast.next.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode head1=A;
        ListNode head2=slow.next;
        slow.next=null;

        ListNode head=reverseList(head2);

        while(head1!=null && head!=null)
        {
            if(head1.val!=head.val)
            {
                return 0;
            }
            head1=head1.next;
            head=head.next;
        }

        return 1;
    }

    public ListNode reverseList(ListNode head)
    {
        ListNode curr=head;
        ListNode prev=null;

        while(curr!=null)
        {
            ListNode temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;
    }
}
