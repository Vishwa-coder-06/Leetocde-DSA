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
    public int numComponents(ListNode head, int[] nums) {
       Set<Integer> st=new HashSet<>();
       for(int num:nums) st.add(num);

       int cnt=0;
       boolean cons=false;
       for(ListNode curr=head;curr!=null;curr=curr.next){
        if(st.contains(curr.val)){
            if(!cons){
                cnt++;
                cons=true;
            }   
        }
        else cons=false;
       }
       return cnt;
    }
}