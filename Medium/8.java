// 8.String to Integer (atoi)
// https://leetcode.com/problems/string-to-integer-atoi/

class Solution {
    public int myAtoi(String s) {
        int i=0;
        int n=s.length();
        while(i<n && s.charAt(i)==' ') // leading whitespaces
            i++;

        int sign=1; //signedness
        if(i<n && s.charAt(i)=='-')
        {
            sign=-1;
            i++;
        }
        else if(i<n && s.charAt(i)=='+')
            i++;


        int sum=0;
        while(i<n && s.charAt(i)>='0' && s.charAt(i)<='9')
        {
            int digit=s.charAt(i)-'0';

            // checking overflows and underflows
            if(sum>Integer.MAX_VALUE/10 || 
            (sum==Integer.MAX_VALUE/10 && 
            ((sign==1 && digit>7)||sign==-1 && digit>=8)))
                return (sign==1)?Integer.MAX_VALUE:Integer.MIN_VALUE;
            sum=sum*10+digit;
            i++;
        }
        return sum*sign;
    }
}