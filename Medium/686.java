// 686. Repeated String Match
// https://leetcode.com/problems/repeated-string-match/

class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder ans=new StringBuilder();
        int count=0;
        while(ans.length()<b.length())
        {
            ans.append(a);
            count++;
        }
        if(ans.toString().contains(b)) // contains is not used in the loop as it is expensive
            return count;
        ans.append(a);
        count++;
        return (ans.toString().contains(b))?count:-1;
    }
}