// 14. Longest Common Prefix
// https://leetcode.com/problems/longest-common-prefix/

class Solution {
    public String longestCommonPrefix(String[] strs) {
        int min=Integer.MAX_VALUE;
        String common="";
        for(int i=0;i<strs.length;i++)
        {
            min=Math.min(min,strs[i].length());
            if(min==strs[i].length())
                common=strs[i];
        }
        if(common=="" || strs.length==0)
            return "";
        
        for(int i=0;i<min;i++)
        {
            String prefix=common.substring(0,common.length()-i);
            int flag=1;
            for(int j=0;j<strs.length;j++)
            {
                if(!strs[j].startsWith(prefix))
                {
                    flag=0;
                    break;
                }
            }
            if(flag==1)
                return prefix;
        }
        return "";

    }
}