// 796. Rotate String
// https://leetcode.com/problems/rotate-string/

// Similar to 459: Repeated Substring Pattern

class Solution {
    public boolean rotateString(String s, String goal) {
        String ans=s+s;
        if(s.length()!=goal.length())
            return false;
        return ans.contains(goal);
    }
}