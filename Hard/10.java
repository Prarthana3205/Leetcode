/*
10. Regular Expression Matching
https://leetcode.com/problems/regular-expression-matching/

Approach: Dynamic Programming.
dp[i][j] is true if first i characters in s matches the first j characters in p.
 */
class Solution {
    public boolean isMatch(String s, String p) {
        int m=s.length();
        int n=p.length();
        boolean[][] dp=new boolean[m+1][n+1];
        dp[0][0]=true; // empty string matches empty pattern

        // This loop is to handle patterns like a*, a*b*, a*b*c* etc. which can match empty string
        for(int j=2;j<=n;j++) 
        {
            if(p.charAt(j-1)=='*')
                dp[0][j]=dp[0][j-2];
        }

        for(int i=1;i<=m;i++)
        {
            char sc=s.charAt(i-1);
            for(int j=1;j<=n;j++)
            { 
                char pc=p.charAt(j-1);

                // Case 1: If current characters match or pattern has '.'
                if(sc==pc || pc=='.')
                    dp[i][j]=dp[i-1][j-1]; // we only need to check whether the remaining prefixes match.
                
                // Case 2: If pattern has '*', we have two sub-cases
                else if(pc=='*')
                {
                    // Case 2a: matching zero occurrences of the preceding element
                    dp[i][j]=dp[i][j-2]; // we eliminate the preceding element and '*' from the pattern
                    // Case 2b: matching one or more occurrences of the preceding element
                    char prev=p.charAt(j-2);
                    if(prev==sc || prev=='.') 
                        dp[i][j]=dp[i][j] || dp[i-1][j]; // 0 occurrence || 1 or more occurrences(we consume one character from s)
                }
            }
        }
        return dp[m][n];
    }
}