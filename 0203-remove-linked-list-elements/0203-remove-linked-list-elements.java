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
    public static ListNode removeElements(ListNode head, int val) {
        if(head==null){
            return head;

        }while(head!=null && head.val==val){
            head=head.next;
        }
        ListNode curr=head;
        while(curr!=null && curr.next!=null){
            if(curr.next.val==val){
                curr.next=curr.next.next;
            
            }else{
                curr=curr.next;
            }
           

        }
         return head;
    }
        public static void print(ListNode head){
            ListNode temp=head;
            while(temp!=null){
                System.out.println(temp.val + " ");
                temp=temp.next;
                    }
        
    }
     public static void main(String[] args){
        int val=9;
        ListNode head=new ListNode(1);
        head.next=new ListNode(4);
        head.next.next=new ListNode(3);
        head.next.next.next=new ListNode(9);
        ListNode result=removeElements(head,val);
        print(result);

    }

}