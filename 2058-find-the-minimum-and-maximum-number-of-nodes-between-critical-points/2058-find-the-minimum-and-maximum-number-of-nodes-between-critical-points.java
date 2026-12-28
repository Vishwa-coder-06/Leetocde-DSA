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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if(head==null || head.next==null) return new int[]{-1,-1};

        ListNode prev=head;
        ListNode curr=head.next;
        int idx=2;
        int fi=-1;
        int li=-1;
        int minDis=Integer.MAX_VALUE;
        while(curr.next!=null){
            ListNode next=curr.next;
            boolean crit=(curr.val > prev.val && curr.val > next.val) ||
             (curr.val < prev.val && curr.val < next.val);
            if(crit){
                if(li!=-1) minDis=Math.min(minDis,idx-li);
                if(fi==-1) fi=idx;
                li=idx;
            }
            prev=curr;
            curr=next;
            idx++;
        }
        if(fi==-1 || fi==li) return new int[]{-1,-1};
        return new int[]{minDis,li-fi};
        
    }
}