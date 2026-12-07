// 520. Detect Capital
// https://leetcode.com/problems/detect-capital/

// Optimal in terms of time and space complexity
class Solution {
    public boolean detectCapitalUse(String word) {
        int upper=0;
        for(int i=0;i<word.length();i++)
        {
            if(Character.isUpperCase(word.charAt(i)))
                upper++;
        }
        return upper==0||upper==word.length()||
        (upper==1 && Character.isUpperCase(word.charAt(0)));
    }
}

/* 
// Optimal in terms of time complexity
class Solution {
    public boolean detectCapitalUse(String word) {
        String lower=word.toLowerCase();
        String upper=word.toUpperCase();
        if(word.equals(lower) || word.equals(upper))
            return true;
            
        String first=word.substring(0,1);
        String rest=word.substring(1);
        if(first.equals(first.toUpperCase()) && rest.equals(rest.toLowerCase()))
            return true;
        return false;
    }
}
*/