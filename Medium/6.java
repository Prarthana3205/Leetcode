// 6.ZigZag Conversion
// https://leetcode.com/problems/zigzag-conversion/

class Solution {
    public String convert(String s, int numRows) {
        if(numRows<2 || numRows>s.length())
            return s;

        StringBuilder[] rows=new StringBuilder[numRows];
        for(int i=0;i<numRows;i++)
            rows[i]=new StringBuilder();

        int curr=0;
        int dir=1;
        for(int i=0;i<s.length();i++)
        {
            rows[curr].append(s.charAt(i));
            if(curr==0)
                dir=1; // Vertically downwards
            else if(curr==numRows-1)
                dir=-1; // Diagonally Upwards
            curr+=dir;
        } 

        StringBuilder res=new StringBuilder();
        for(int j=0;j<numRows;j++)
            res.append(rows[j]);
        return res.toString();
    }
}