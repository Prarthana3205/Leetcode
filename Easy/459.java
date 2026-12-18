/* 
459. Repeated Substring Pattern
https://leetcode.com/problems/repeated-substring-pattern/

Approach: The original string is periodic. Its pattern can start at different positions within the doubled string.
Removing the first and last characters ensures that a match cannot simply be the original string at its original starting position.
Instead, a match must occur at a shifted position, which indicates a repeating pattern.
 */

class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String ans=s+s;
        ans=ans.substring(1,ans.length()-1);
        return ans.contains(s);
    }
}