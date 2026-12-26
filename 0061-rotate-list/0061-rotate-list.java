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
    public static ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }
        int len=0;
        ListNode temp=head;
          while(temp!=null){
            temp=temp.next;
            len++;
          }
          k=k%len;
        for(int i=0;i<k;i++){
            ListNode curr=head;
            while(curr.next.next!=null){
                curr=curr.next;
            }
            ListNode last=curr.next;
            curr.next=null;
            last.next=head;
            head=last;
        }
        return head;
    }
        public static void print(ListNode head){
            ListNode temp=head;
            if(temp!=null){
                System.out.println(temp.val + " ");
                temp=temp.next;
            }
        }
        
    
    public static void main(String[] args){
        ListNode head=new ListNode(1);
        head.next=new ListNode(4);
        head.next.next=new ListNode(3);
        head.next.next.next=new ListNode(9);
        int k=2;
        ListNode result=rotateRight(head,k);
        print(result);

    }

}