class Solution {
    public static  String addBinary(String a, String b) {
        int m=a.length()-1;
        int n=b.length()-1;
        int carry=0;
        String result="";
        while(m>=0 || n>=0 || carry==1){
            int sum=carry;
            if(m>=0){
                sum+=a.charAt(m)-'0';
                m--;
            }if(n>=0){
                sum+=b.charAt(n)-'0';
                n--;
            }
           result=(sum%2)+result;
            carry=sum/2;
        }
        return result;
        
    }
    public static void main(String[] args){
        String a="1010";
        String b="0101";
        System.out.println(addBinary(a,b));
    }
}