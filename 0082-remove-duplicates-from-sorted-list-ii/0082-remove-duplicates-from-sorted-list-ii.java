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
    public static ListNode deleteDuplicates(ListNode head) {
        if(head==null){
            return null;
        }
        
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode prev=dummy;
        ListNode curr=head;
        while(curr!=null){
            if(curr.next!=null && curr.val==curr.next.val){
            int duplicate=curr.val;
        
            while(curr!=null && curr.val==duplicate){
               curr=curr.next;
            }
            prev.next=curr;
        }else{
            prev=curr;
            curr=curr.next;
        }
    }
        return dummy.next;
        
    }
     public static void print(ListNode head) {

        while(head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
    }
     public static void main(String[] args){
        ListNode head=new ListNode(8);
        head.next=new ListNode(0);
        head.next.next= new ListNode(2);
        head.next.next.next=new ListNode(5);
        head.next.next.next.next=new ListNode(4);
        ListNode result= deleteDuplicates(head);
        print(result);
    }

}