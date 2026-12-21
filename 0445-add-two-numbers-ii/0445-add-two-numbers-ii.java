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
    ListNode revLL(ListNode head){
        ListNode prev=null;
        ListNode curr=head;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
    ListNode add(ListNode l1,ListNode l2){
        ListNode res=new ListNode(-1);
        ListNode tail=res;
        int carry=0;
        while(l1!=null || l2 !=null || carry!=0){
            int d1=(l1!=null)?l1.val:0;
            int d2=(l2!=null)?l2.val:0;
            int sum=d1+d2+carry;
            int d=sum%10;
            carry=sum/10;

            ListNode nw=new ListNode(d);
            tail.next=nw;
            tail=tail.next;
            l1=(l1!=null)?l1.next:null;
            l2=(l2!=null)?l2.next:null;
        }
        return res.next;
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        l1=revLL(l1);
        l2=revLL(l2);
        ListNode result=add(l1,l2);
        return revLL(result);
        
    }
}