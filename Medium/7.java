// 7.Reverse Integer
// https://leetcode.com/problems/reverse-integer/

class Solution {
    public int reverse(int x) {
        int sum=0;
        while(x!=0)
        {
            int rem=x%10;   
            
            // check for overflow and underflow conditions
            // note that we are using Integer.MIN_VALUE/10 and Integer.MAX_VALUE/10 to avoid overflow when multiplying by 10.     
            if(sum<Integer.MIN_VALUE/10 || (sum==Integer.MIN_VALUE/10 && rem<-8))
                return 0;
            if(sum>Integer.MAX_VALUE/10 ||(sum==Integer.MAX_VALUE/10 && rem>7))
                return 0;
            sum=sum*10+rem;
            x/=10;
        }
        return sum;
    }
}