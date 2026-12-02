class Solution {

    public static int titleToNumber(String columnTitle) {

        int result = 0;

        for(int i = 0; i < columnTitle.length(); i++) {

            char ch = columnTitle.charAt(i);

            result = result * 26 + (ch - 'A' + 1);
        }

        return result;
    }

    public static void main(String[] args) {

        String columnTitle = "AB";

        System.out.println(titleToNumber(columnTitle));
    }
}